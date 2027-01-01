package com.nivora.app.data.db;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverter;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;
import android.content.Context;
import com.nivora.app.data.db.entities.BadgeEntity;
import com.nivora.app.data.db.entities.ChallengeEntity;
import com.nivora.app.data.db.entities.DoctorEntity;
import com.nivora.app.data.db.entities.FoodItemEntity;
import com.nivora.app.data.db.entities.FoodLogEntity;
import com.nivora.app.data.db.entities.LabBiomarkerEntity;
import com.nivora.app.data.db.entities.LabReportEntity;
import com.nivora.app.data.db.entities.MeasurementEntity;
import com.nivora.app.data.db.entities.UserEntity;
import com.nivora.app.health.ActivityLevel;
import com.nivora.app.health.FitnessGoal;
import com.nivora.app.health.FoodPreference;
import com.nivora.app.health.Sex;
import net.sqlcipher.database.SupportFactory;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&\u00a8\u0006\u0012"}, d2 = {"Lcom/nivora/app/data/db/NivoraDatabase;", "Landroidx/room/RoomDatabase;", "()V", "challengeDao", "Lcom/nivora/app/data/db/ChallengeDao;", "doctorDao", "Lcom/nivora/app/data/db/DoctorDao;", "foodItemDao", "Lcom/nivora/app/data/db/FoodItemDao;", "foodLogDao", "Lcom/nivora/app/data/db/FoodLogDao;", "labReportDao", "Lcom/nivora/app/data/db/LabReportDao;", "measurementDao", "Lcom/nivora/app/data/db/MeasurementDao;", "userDao", "Lcom/nivora/app/data/db/UserDao;", "Companion", "app_release"})
@androidx.room.Database(entities = {com.nivora.app.data.db.entities.UserEntity.class, com.nivora.app.data.db.entities.MeasurementEntity.class, com.nivora.app.data.db.entities.FoodItemEntity.class, com.nivora.app.data.db.entities.FoodLogEntity.class, com.nivora.app.data.db.entities.LabReportEntity.class, com.nivora.app.data.db.entities.LabBiomarkerEntity.class, com.nivora.app.data.db.entities.ChallengeEntity.class, com.nivora.app.data.db.entities.BadgeEntity.class, com.nivora.app.data.db.entities.DoctorEntity.class}, version = 5, exportSchema = true)
@androidx.room.TypeConverters(value = {com.nivora.app.data.db.NivoraConverters.class})
public abstract class NivoraDatabase extends androidx.room.RoomDatabase {
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_1_2 = null;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_2_3 = null;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_3_4 = null;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_4_5 = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.data.db.NivoraDatabase.Companion Companion = null;
    
    public NivoraDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nivora.app.data.db.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nivora.app.data.db.MeasurementDao measurementDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nivora.app.data.db.FoodItemDao foodItemDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nivora.app.data.db.FoodLogDao foodLogDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nivora.app.data.db.LabReportDao labReportDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nivora.app.data.db.ChallengeDao challengeDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nivora.app.data.db.DoctorDao doctorDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006\u00a8\u0006\u0013"}, d2 = {"Lcom/nivora/app/data/db/NivoraDatabase$Companion;", "", "()V", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "getMIGRATION_1_2", "()Landroidx/room/migration/Migration;", "MIGRATION_2_3", "getMIGRATION_2_3", "MIGRATION_3_4", "getMIGRATION_3_4", "MIGRATION_4_5", "getMIGRATION_4_5", "create", "Lcom/nivora/app/data/db/NivoraDatabase;", "context", "Landroid/content/Context;", "passphrase", "", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.room.migration.Migration getMIGRATION_1_2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.room.migration.Migration getMIGRATION_2_3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.room.migration.Migration getMIGRATION_3_4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.room.migration.Migration getMIGRATION_4_5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.nivora.app.data.db.NivoraDatabase create(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.NotNull()
        byte[] passphrase) {
            return null;
        }
    }
}