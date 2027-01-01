package com.nivora.app.data.db

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import android.content.Context
import com.nivora.app.data.db.entities.BadgeEntity
import com.nivora.app.data.db.entities.ChallengeEntity
import com.nivora.app.data.db.entities.DoctorEntity
import com.nivora.app.data.db.entities.FoodItemEntity
import com.nivora.app.data.db.entities.FoodLogEntity
import com.nivora.app.data.db.entities.LabBiomarkerEntity
import com.nivora.app.data.db.entities.LabReportEntity
import com.nivora.app.data.db.entities.MeasurementEntity
import com.nivora.app.data.db.entities.UserEntity
import com.nivora.app.health.ActivityLevel
import com.nivora.app.health.FitnessGoal
import com.nivora.app.health.FoodPreference
import com.nivora.app.health.Sex
import net.sqlcipher.database.SupportFactory

@Database(
    entities = [UserEntity::class, MeasurementEntity::class, FoodItemEntity::class, FoodLogEntity::class,
                LabReportEntity::class, LabBiomarkerEntity::class,
                ChallengeEntity::class, BadgeEntity::class, DoctorEntity::class],
    version = 5,
    exportSchema = true
)
@TypeConverters(NivoraConverters::class)
abstract class NivoraDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun measurementDao(): MeasurementDao
    abstract fun foodItemDao(): FoodItemDao
    abstract fun foodLogDao(): FoodLogDao
    abstract fun labReportDao(): LabReportDao
    abstract fun challengeDao(): ChallengeDao
    abstract fun doctorDao(): DoctorDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS food_items (
                        id TEXT PRIMARY KEY NOT NULL,
                        nameEn TEXT NOT NULL,
                        nameHi TEXT,
                        category TEXT NOT NULL,
                        region TEXT,
                        caloriesPer100g REAL NOT NULL,
                        proteinPer100g REAL NOT NULL,
                        carbsPer100g REAL NOT NULL,
                        fatPer100g REAL NOT NULL,
                        fibrePer100g REAL NOT NULL,
                        servingSizeG REAL NOT NULL,
                        servingName TEXT NOT NULL,
                        isUserAdded INTEGER NOT NULL DEFAULT 0,
                        source TEXT NOT NULL DEFAULT 'IFCT_2017'
                    )
                """.trimIndent())
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS food_logs (
                        id TEXT PRIMARY KEY NOT NULL,
                        userId TEXT NOT NULL,
                        foodItemId TEXT NOT NULL,
                        foodName TEXT NOT NULL,
                        mealType TEXT NOT NULL,
                        servings REAL NOT NULL,
                        servingSizeG REAL NOT NULL,
                        caloriesKcal REAL NOT NULL,
                        proteinG REAL NOT NULL,
                        carbsG REAL NOT NULL,
                        fatG REAL NOT NULL,
                        fibreG REAL NOT NULL,
                        loggedAt INTEGER NOT NULL,
                        FOREIGN KEY(userId) REFERENCES users(id) ON DELETE CASCADE
                    )
                """.trimIndent())
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS lab_reports (
                        id TEXT PRIMARY KEY NOT NULL,
                        userId TEXT NOT NULL,
                        reportName TEXT NOT NULL,
                        reportDateMs INTEGER NOT NULL,
                        labName TEXT NOT NULL,
                        uploadedAtMs INTEGER NOT NULL,
                        localFilePath TEXT NOT NULL,
                        ocrText TEXT NOT NULL,
                        status TEXT NOT NULL,
                        FOREIGN KEY(userId) REFERENCES users(id) ON DELETE CASCADE
                    )
                """.trimIndent())
                db.execSQL("CREATE INDEX IF NOT EXISTS index_lab_reports_userId ON lab_reports(userId)")
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS lab_biomarkers (
                        id TEXT PRIMARY KEY NOT NULL,
                        reportId TEXT NOT NULL,
                        name TEXT NOT NULL,
                        value REAL NOT NULL,
                        unit TEXT NOT NULL,
                        refLow REAL,
                        refHigh REAL,
                        status TEXT NOT NULL,
                        interpretation TEXT NOT NULL,
                        FOREIGN KEY(reportId) REFERENCES lab_reports(id) ON DELETE CASCADE
                    )
                """.trimIndent())
                db.execSQL("CREATE INDEX IF NOT EXISTS index_lab_biomarkers_reportId ON lab_biomarkers(reportId)")
            }
        }

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS challenges (
                        id TEXT PRIMARY KEY NOT NULL,
                        title TEXT NOT NULL,
                        description TEXT NOT NULL,
                        type TEXT NOT NULL,
                        targetValue REAL NOT NULL,
                        unit TEXT NOT NULL,
                        durationDays INTEGER NOT NULL,
                        startedAtMs INTEGER NOT NULL,
                        completedAtMs INTEGER,
                        currentProgress REAL NOT NULL,
                        isActive INTEGER NOT NULL,
                        badgeId TEXT
                    )
                """.trimIndent())
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS badges (
                        id TEXT PRIMARY KEY NOT NULL,
                        name TEXT NOT NULL,
                        description TEXT NOT NULL,
                        iconEmoji TEXT NOT NULL,
                        earnedAtMs INTEGER NOT NULL,
                        category TEXT NOT NULL
                    )
                """.trimIndent())
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS doctors (
                        id TEXT PRIMARY KEY NOT NULL,
                        name TEXT NOT NULL,
                        specialty TEXT NOT NULL,
                        clinicName TEXT NOT NULL,
                        city TEXT NOT NULL,
                        phone TEXT NOT NULL,
                        isVerified INTEGER NOT NULL,
                        rating REAL NOT NULL,
                        reviewCount INTEGER NOT NULL,
                        consultationFee INTEGER NOT NULL,
                        availableOnline INTEGER NOT NULL,
                        languages TEXT NOT NULL,
                        isFavorite INTEGER NOT NULL
                    )
                """.trimIndent())
            }
        }

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE users ADD COLUMN avatarUri TEXT")
                db.execSQL("ALTER TABLE users ADD COLUMN whatsapp TEXT")
                db.execSQL("ALTER TABLE users ADD COLUMN instagram TEXT")
                db.execSQL("ALTER TABLE users ADD COLUMN facebook TEXT")
                db.execSQL("ALTER TABLE users ADD COLUMN youtube TEXT")
            }
        }

        fun create(context: Context, passphrase: ByteArray): NivoraDatabase {
            val factory = SupportFactory(passphrase)
            return Room.databaseBuilder(context, NivoraDatabase::class.java, "nivora.db")
                .openHelperFactory(factory)
                .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                .build()
        }
    }
}

class NivoraConverters {
    @TypeConverter fun sexToString(v: Sex): String = v.name
    @TypeConverter fun stringToSex(v: String): Sex = Sex.valueOf(v)

    @TypeConverter fun activityToString(v: ActivityLevel): String = v.name
    @TypeConverter fun stringToActivity(v: String): ActivityLevel = ActivityLevel.valueOf(v)

    @TypeConverter fun goalToString(v: FitnessGoal): String = v.name
    @TypeConverter fun stringToGoal(v: String): FitnessGoal = FitnessGoal.valueOf(v)

    @TypeConverter fun foodPrefToString(v: FoodPreference): String = v.name
    @TypeConverter fun stringToFoodPref(v: String): FoodPreference = FoodPreference.valueOf(v)
}
