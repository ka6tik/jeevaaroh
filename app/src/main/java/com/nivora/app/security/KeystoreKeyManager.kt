package com.nivora.app.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import androidx.core.content.edit
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * Envelope encryption for the SQLCipher database passphrase.
 *
 * Architecture:
 *   DEK  = 32-byte random data-encryption key (encrypts the DB via SQLCipher)
 *   KEK  = AES-256-GCM key stored in Android Keystore hardware (never leaves secure element)
 *   Blob = KEK.encrypt(DEK) stored in SharedPreferences as "wrapped_dek"
 *
 * On first run:  generate DEK + KEK, wrap DEK, persist blob.
 * On every run:  load blob, unwrap with KEK → DEK → pass to SQLCipher.
 *
 * The raw DEK never touches disk; the KEK never leaves the Keystore.
 * Loss of the device (factory reset / Keystore wipe) = permanent data loss.
 * For cloud backup key recovery, derive the KEK from a user passphrase with Argon2
 * and store the encrypted KEK blob server-side — not implemented here.
 */
object KeystoreKeyManager {

    private const val KEYSTORE_PROVIDER = "AndroidKeyStore"
    private const val KEY_ALIAS = "nivora_db_kek"
    private const val PREFS_NAME = "nivora_key_store"
    private const val PREF_WRAPPED_DEK = "wrapped_dek"
    private const val TRANSFORMATION = "AES/GCM/NoPadding"
    private const val GCM_TAG_LENGTH = 128
    // IV is prepended to the wrapped blob: first 12 bytes = IV, rest = ciphertext + tag
    private const val GCM_IV_LENGTH = 12
    private const val DEK_LENGTH_BYTES = 32

    /**
     * Returns the database passphrase. Creates and persists a new one on first call.
     * The returned array must be zeroed by the caller after use if security demands it.
     */
    fun getOrCreateDatabaseKey(context: Context): ByteArray {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val wrappedDek = prefs.getString(PREF_WRAPPED_DEK, null)

        return if (wrappedDek == null) {
            val dek = generateDek()
            val blob = wrapDek(dek, getOrCreateKek())
            prefs.edit { putString(PREF_WRAPPED_DEK, android.util.Base64.encodeToString(blob, android.util.Base64.NO_WRAP)) }
            dek
        } else {
            val blob = android.util.Base64.decode(wrappedDek, android.util.Base64.NO_WRAP)
            unwrapDek(blob, getKek())
        }
    }

    private fun generateDek(): ByteArray =
        ByteArray(DEK_LENGTH_BYTES).also { java.security.SecureRandom().nextBytes(it) }

    private fun getOrCreateKek(): SecretKey {
        val ks = KeyStore.getInstance(KEYSTORE_PROVIDER).apply { load(null) }
        if (ks.containsAlias(KEY_ALIAS)) return ks.getKey(KEY_ALIAS, null) as SecretKey

        val spec = KeyGenParameterSpec.Builder(
            KEY_ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .setUserAuthenticationRequired(false) // set true + setUserAuthenticationValidityDurationSeconds to require biometric
            .build()

        return KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, KEYSTORE_PROVIDER)
            .apply { init(spec) }
            .generateKey()
    }

    private fun getKek(): SecretKey {
        val ks = KeyStore.getInstance(KEYSTORE_PROVIDER).apply { load(null) }
        return ks.getKey(KEY_ALIAS, null) as? SecretKey
            ?: error("Keystore key missing — app data is unrecoverable without reinstall")
    }

    private fun wrapDek(dek: ByteArray, kek: SecretKey): ByteArray {
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, kek)
        val iv = cipher.iv          // Keystore-generated IV, always 12 bytes for GCM
        val encrypted = cipher.doFinal(dek)
        // Layout: [12-byte IV][ciphertext + 16-byte GCM tag]
        return iv + encrypted
    }

    private fun unwrapDek(blob: ByteArray, kek: SecretKey): ByteArray {
        require(blob.size > GCM_IV_LENGTH) { "Wrapped DEK blob is too short" }
        val iv = blob.copyOfRange(0, GCM_IV_LENGTH)
        val ciphertext = blob.copyOfRange(GCM_IV_LENGTH, blob.size)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, kek, GCMParameterSpec(GCM_TAG_LENGTH, iv))
        return cipher.doFinal(ciphertext)
    }
}
