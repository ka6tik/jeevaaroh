package com.nivora.app.security;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/**
 * Envelope encryption for the SQLCipher database passphrase.
 *
 * Architecture:
 *  DEK  = 32-byte random data-encryption key (encrypts the DB via SQLCipher)
 *  KEK  = AES-256-GCM key stored in Android Keystore hardware (never leaves secure element)
 *  Blob = KEK.encrypt(DEK) stored in SharedPreferences as "wrapped_dek"
 *
 * On first run:  generate DEK + KEK, wrap DEK, persist blob.
 * On every run:  load blob, unwrap with KEK → DEK → pass to SQLCipher.
 *
 * The raw DEK never touches disk; the KEK never leaves the Keystore.
 * Loss of the device (factory reset / Keystore wipe) = permanent data loss.
 * For cloud backup key recovery, derive the KEK from a user passphrase with Argon2
 * and store the encrypted KEK blob server-side — not implemented here.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/nivora/app/security/KeystoreKeyManager;", "", "()V", "DEK_LENGTH_BYTES", "", "GCM_IV_LENGTH", "GCM_TAG_LENGTH", "KEYSTORE_PROVIDER", "", "KEY_ALIAS", "PREFS_NAME", "PREF_WRAPPED_DEK", "TRANSFORMATION", "generateDek", "", "getKek", "Ljavax/crypto/SecretKey;", "getOrCreateDatabaseKey", "context", "Landroid/content/Context;", "getOrCreateKek", "unwrapDek", "blob", "kek", "wrapDek", "dek", "app_release"})
public final class KeystoreKeyManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEYSTORE_PROVIDER = "AndroidKeyStore";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_ALIAS = "nivora_db_kek";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "nivora_key_store";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREF_WRAPPED_DEK = "wrapped_dek";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int GCM_TAG_LENGTH = 128;
    private static final int GCM_IV_LENGTH = 12;
    private static final int DEK_LENGTH_BYTES = 32;
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.security.KeystoreKeyManager INSTANCE = null;
    
    private KeystoreKeyManager() {
        super();
    }
    
    /**
     * Returns the database passphrase. Creates and persists a new one on first call.
     * The returned array must be zeroed by the caller after use if security demands it.
     */
    @org.jetbrains.annotations.NotNull()
    public final byte[] getOrCreateDatabaseKey(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    private final byte[] generateDek() {
        return null;
    }
    
    private final javax.crypto.SecretKey getOrCreateKek() {
        return null;
    }
    
    private final javax.crypto.SecretKey getKek() {
        return null;
    }
    
    private final byte[] wrapDek(byte[] dek, javax.crypto.SecretKey kek) {
        return null;
    }
    
    private final byte[] unwrapDek(byte[] blob, javax.crypto.SecretKey kek) {
        return null;
    }
}