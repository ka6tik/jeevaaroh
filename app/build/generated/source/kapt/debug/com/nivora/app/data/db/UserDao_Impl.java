package com.nivora.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nivora.app.data.db.entities.UserEntity;
import com.nivora.app.health.ActivityLevel;
import com.nivora.app.health.FitnessGoal;
import com.nivora.app.health.FoodPreference;
import com.nivora.app.health.Sex;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserEntity> __insertionAdapterOfUserEntity;

  private final NivoraConverters __nivoraConverters = new NivoraConverters();

  private final EntityDeletionOrUpdateAdapter<UserEntity> __updateAdapterOfUserEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserEntity = new EntityInsertionAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `users` (`id`,`name`,`email`,`phone`,`dateOfBirth`,`sex`,`genderIdentity`,`heightCm`,`country`,`state`,`city`,`foodPreference`,`allergies`,`activityLevel`,`fitnessGoal`,`createdAt`,`updatedAt`,`avatarUri`,`whatsapp`,`instagram`,`facebook`,`youtube`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPhone());
        }
        statement.bindLong(5, entity.getDateOfBirth());
        final String _tmp = __nivoraConverters.sexToString(entity.getSex());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        if (entity.getGenderIdentity() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGenderIdentity());
        }
        statement.bindDouble(8, entity.getHeightCm());
        if (entity.getCountry() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCountry());
        }
        if (entity.getState() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getState());
        }
        if (entity.getCity() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCity());
        }
        final String _tmp_1 = __nivoraConverters.foodPrefToString(entity.getFoodPreference());
        if (_tmp_1 == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, _tmp_1);
        }
        if (entity.getAllergies() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getAllergies());
        }
        final String _tmp_2 = __nivoraConverters.activityToString(entity.getActivityLevel());
        if (_tmp_2 == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, _tmp_2);
        }
        final String _tmp_3 = __nivoraConverters.goalToString(entity.getFitnessGoal());
        if (_tmp_3 == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, _tmp_3);
        }
        statement.bindLong(16, entity.getCreatedAt());
        statement.bindLong(17, entity.getUpdatedAt());
        if (entity.getAvatarUri() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getAvatarUri());
        }
        if (entity.getWhatsapp() == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.getWhatsapp());
        }
        if (entity.getInstagram() == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, entity.getInstagram());
        }
        if (entity.getFacebook() == null) {
          statement.bindNull(21);
        } else {
          statement.bindString(21, entity.getFacebook());
        }
        if (entity.getYoutube() == null) {
          statement.bindNull(22);
        } else {
          statement.bindString(22, entity.getYoutube());
        }
      }
    };
    this.__updateAdapterOfUserEntity = new EntityDeletionOrUpdateAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `users` SET `id` = ?,`name` = ?,`email` = ?,`phone` = ?,`dateOfBirth` = ?,`sex` = ?,`genderIdentity` = ?,`heightCm` = ?,`country` = ?,`state` = ?,`city` = ?,`foodPreference` = ?,`allergies` = ?,`activityLevel` = ?,`fitnessGoal` = ?,`createdAt` = ?,`updatedAt` = ?,`avatarUri` = ?,`whatsapp` = ?,`instagram` = ?,`facebook` = ?,`youtube` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPhone());
        }
        statement.bindLong(5, entity.getDateOfBirth());
        final String _tmp = __nivoraConverters.sexToString(entity.getSex());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        if (entity.getGenderIdentity() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGenderIdentity());
        }
        statement.bindDouble(8, entity.getHeightCm());
        if (entity.getCountry() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCountry());
        }
        if (entity.getState() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getState());
        }
        if (entity.getCity() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCity());
        }
        final String _tmp_1 = __nivoraConverters.foodPrefToString(entity.getFoodPreference());
        if (_tmp_1 == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, _tmp_1);
        }
        if (entity.getAllergies() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getAllergies());
        }
        final String _tmp_2 = __nivoraConverters.activityToString(entity.getActivityLevel());
        if (_tmp_2 == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, _tmp_2);
        }
        final String _tmp_3 = __nivoraConverters.goalToString(entity.getFitnessGoal());
        if (_tmp_3 == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, _tmp_3);
        }
        statement.bindLong(16, entity.getCreatedAt());
        statement.bindLong(17, entity.getUpdatedAt());
        if (entity.getAvatarUri() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getAvatarUri());
        }
        if (entity.getWhatsapp() == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.getWhatsapp());
        }
        if (entity.getInstagram() == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, entity.getInstagram());
        }
        if (entity.getFacebook() == null) {
          statement.bindNull(21);
        } else {
          statement.bindString(21, entity.getFacebook());
        }
        if (entity.getYoutube() == null) {
          statement.bindNull(22);
        } else {
          statement.bindString(22, entity.getYoutube());
        }
        if (entity.getId() == null) {
          statement.bindNull(23);
        } else {
          statement.bindString(23, entity.getId());
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM users WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final UserEntity user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserEntity.insert(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final UserEntity user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfUserEntity.handle(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserEntity> observeById(final String id) {
    final String _sql = "SELECT * FROM users WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "dateOfBirth");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfGenderIdentity = CursorUtil.getColumnIndexOrThrow(_cursor, "genderIdentity");
          final int _cursorIndexOfHeightCm = CursorUtil.getColumnIndexOrThrow(_cursor, "heightCm");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfFoodPreference = CursorUtil.getColumnIndexOrThrow(_cursor, "foodPreference");
          final int _cursorIndexOfAllergies = CursorUtil.getColumnIndexOrThrow(_cursor, "allergies");
          final int _cursorIndexOfActivityLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "activityLevel");
          final int _cursorIndexOfFitnessGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "fitnessGoal");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfAvatarUri = CursorUtil.getColumnIndexOrThrow(_cursor, "avatarUri");
          final int _cursorIndexOfWhatsapp = CursorUtil.getColumnIndexOrThrow(_cursor, "whatsapp");
          final int _cursorIndexOfInstagram = CursorUtil.getColumnIndexOrThrow(_cursor, "instagram");
          final int _cursorIndexOfFacebook = CursorUtil.getColumnIndexOrThrow(_cursor, "facebook");
          final int _cursorIndexOfYoutube = CursorUtil.getColumnIndexOrThrow(_cursor, "youtube");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final long _tmpDateOfBirth;
            _tmpDateOfBirth = _cursor.getLong(_cursorIndexOfDateOfBirth);
            final Sex _tmpSex;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfSex)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfSex);
            }
            _tmpSex = __nivoraConverters.stringToSex(_tmp);
            final String _tmpGenderIdentity;
            if (_cursor.isNull(_cursorIndexOfGenderIdentity)) {
              _tmpGenderIdentity = null;
            } else {
              _tmpGenderIdentity = _cursor.getString(_cursorIndexOfGenderIdentity);
            }
            final double _tmpHeightCm;
            _tmpHeightCm = _cursor.getDouble(_cursorIndexOfHeightCm);
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final String _tmpState;
            if (_cursor.isNull(_cursorIndexOfState)) {
              _tmpState = null;
            } else {
              _tmpState = _cursor.getString(_cursorIndexOfState);
            }
            final String _tmpCity;
            if (_cursor.isNull(_cursorIndexOfCity)) {
              _tmpCity = null;
            } else {
              _tmpCity = _cursor.getString(_cursorIndexOfCity);
            }
            final FoodPreference _tmpFoodPreference;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfFoodPreference)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfFoodPreference);
            }
            _tmpFoodPreference = __nivoraConverters.stringToFoodPref(_tmp_1);
            final String _tmpAllergies;
            if (_cursor.isNull(_cursorIndexOfAllergies)) {
              _tmpAllergies = null;
            } else {
              _tmpAllergies = _cursor.getString(_cursorIndexOfAllergies);
            }
            final ActivityLevel _tmpActivityLevel;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfActivityLevel)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfActivityLevel);
            }
            _tmpActivityLevel = __nivoraConverters.stringToActivity(_tmp_2);
            final FitnessGoal _tmpFitnessGoal;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfFitnessGoal)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfFitnessGoal);
            }
            _tmpFitnessGoal = __nivoraConverters.stringToGoal(_tmp_3);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpAvatarUri;
            if (_cursor.isNull(_cursorIndexOfAvatarUri)) {
              _tmpAvatarUri = null;
            } else {
              _tmpAvatarUri = _cursor.getString(_cursorIndexOfAvatarUri);
            }
            final String _tmpWhatsapp;
            if (_cursor.isNull(_cursorIndexOfWhatsapp)) {
              _tmpWhatsapp = null;
            } else {
              _tmpWhatsapp = _cursor.getString(_cursorIndexOfWhatsapp);
            }
            final String _tmpInstagram;
            if (_cursor.isNull(_cursorIndexOfInstagram)) {
              _tmpInstagram = null;
            } else {
              _tmpInstagram = _cursor.getString(_cursorIndexOfInstagram);
            }
            final String _tmpFacebook;
            if (_cursor.isNull(_cursorIndexOfFacebook)) {
              _tmpFacebook = null;
            } else {
              _tmpFacebook = _cursor.getString(_cursorIndexOfFacebook);
            }
            final String _tmpYoutube;
            if (_cursor.isNull(_cursorIndexOfYoutube)) {
              _tmpYoutube = null;
            } else {
              _tmpYoutube = _cursor.getString(_cursorIndexOfYoutube);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpDateOfBirth,_tmpSex,_tmpGenderIdentity,_tmpHeightCm,_tmpCountry,_tmpState,_tmpCity,_tmpFoodPreference,_tmpAllergies,_tmpActivityLevel,_tmpFitnessGoal,_tmpCreatedAt,_tmpUpdatedAt,_tmpAvatarUri,_tmpWhatsapp,_tmpInstagram,_tmpFacebook,_tmpYoutube);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<UserEntity> observeFirst() {
    final String _sql = "SELECT * FROM users LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "dateOfBirth");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfGenderIdentity = CursorUtil.getColumnIndexOrThrow(_cursor, "genderIdentity");
          final int _cursorIndexOfHeightCm = CursorUtil.getColumnIndexOrThrow(_cursor, "heightCm");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfFoodPreference = CursorUtil.getColumnIndexOrThrow(_cursor, "foodPreference");
          final int _cursorIndexOfAllergies = CursorUtil.getColumnIndexOrThrow(_cursor, "allergies");
          final int _cursorIndexOfActivityLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "activityLevel");
          final int _cursorIndexOfFitnessGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "fitnessGoal");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfAvatarUri = CursorUtil.getColumnIndexOrThrow(_cursor, "avatarUri");
          final int _cursorIndexOfWhatsapp = CursorUtil.getColumnIndexOrThrow(_cursor, "whatsapp");
          final int _cursorIndexOfInstagram = CursorUtil.getColumnIndexOrThrow(_cursor, "instagram");
          final int _cursorIndexOfFacebook = CursorUtil.getColumnIndexOrThrow(_cursor, "facebook");
          final int _cursorIndexOfYoutube = CursorUtil.getColumnIndexOrThrow(_cursor, "youtube");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final long _tmpDateOfBirth;
            _tmpDateOfBirth = _cursor.getLong(_cursorIndexOfDateOfBirth);
            final Sex _tmpSex;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfSex)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfSex);
            }
            _tmpSex = __nivoraConverters.stringToSex(_tmp);
            final String _tmpGenderIdentity;
            if (_cursor.isNull(_cursorIndexOfGenderIdentity)) {
              _tmpGenderIdentity = null;
            } else {
              _tmpGenderIdentity = _cursor.getString(_cursorIndexOfGenderIdentity);
            }
            final double _tmpHeightCm;
            _tmpHeightCm = _cursor.getDouble(_cursorIndexOfHeightCm);
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final String _tmpState;
            if (_cursor.isNull(_cursorIndexOfState)) {
              _tmpState = null;
            } else {
              _tmpState = _cursor.getString(_cursorIndexOfState);
            }
            final String _tmpCity;
            if (_cursor.isNull(_cursorIndexOfCity)) {
              _tmpCity = null;
            } else {
              _tmpCity = _cursor.getString(_cursorIndexOfCity);
            }
            final FoodPreference _tmpFoodPreference;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfFoodPreference)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfFoodPreference);
            }
            _tmpFoodPreference = __nivoraConverters.stringToFoodPref(_tmp_1);
            final String _tmpAllergies;
            if (_cursor.isNull(_cursorIndexOfAllergies)) {
              _tmpAllergies = null;
            } else {
              _tmpAllergies = _cursor.getString(_cursorIndexOfAllergies);
            }
            final ActivityLevel _tmpActivityLevel;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfActivityLevel)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfActivityLevel);
            }
            _tmpActivityLevel = __nivoraConverters.stringToActivity(_tmp_2);
            final FitnessGoal _tmpFitnessGoal;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfFitnessGoal)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfFitnessGoal);
            }
            _tmpFitnessGoal = __nivoraConverters.stringToGoal(_tmp_3);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpAvatarUri;
            if (_cursor.isNull(_cursorIndexOfAvatarUri)) {
              _tmpAvatarUri = null;
            } else {
              _tmpAvatarUri = _cursor.getString(_cursorIndexOfAvatarUri);
            }
            final String _tmpWhatsapp;
            if (_cursor.isNull(_cursorIndexOfWhatsapp)) {
              _tmpWhatsapp = null;
            } else {
              _tmpWhatsapp = _cursor.getString(_cursorIndexOfWhatsapp);
            }
            final String _tmpInstagram;
            if (_cursor.isNull(_cursorIndexOfInstagram)) {
              _tmpInstagram = null;
            } else {
              _tmpInstagram = _cursor.getString(_cursorIndexOfInstagram);
            }
            final String _tmpFacebook;
            if (_cursor.isNull(_cursorIndexOfFacebook)) {
              _tmpFacebook = null;
            } else {
              _tmpFacebook = _cursor.getString(_cursorIndexOfFacebook);
            }
            final String _tmpYoutube;
            if (_cursor.isNull(_cursorIndexOfYoutube)) {
              _tmpYoutube = null;
            } else {
              _tmpYoutube = _cursor.getString(_cursorIndexOfYoutube);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpDateOfBirth,_tmpSex,_tmpGenderIdentity,_tmpHeightCm,_tmpCountry,_tmpState,_tmpCity,_tmpFoodPreference,_tmpAllergies,_tmpActivityLevel,_tmpFitnessGoal,_tmpCreatedAt,_tmpUpdatedAt,_tmpAvatarUri,_tmpWhatsapp,_tmpInstagram,_tmpFacebook,_tmpYoutube);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getFirst(final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "dateOfBirth");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfGenderIdentity = CursorUtil.getColumnIndexOrThrow(_cursor, "genderIdentity");
          final int _cursorIndexOfHeightCm = CursorUtil.getColumnIndexOrThrow(_cursor, "heightCm");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfFoodPreference = CursorUtil.getColumnIndexOrThrow(_cursor, "foodPreference");
          final int _cursorIndexOfAllergies = CursorUtil.getColumnIndexOrThrow(_cursor, "allergies");
          final int _cursorIndexOfActivityLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "activityLevel");
          final int _cursorIndexOfFitnessGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "fitnessGoal");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfAvatarUri = CursorUtil.getColumnIndexOrThrow(_cursor, "avatarUri");
          final int _cursorIndexOfWhatsapp = CursorUtil.getColumnIndexOrThrow(_cursor, "whatsapp");
          final int _cursorIndexOfInstagram = CursorUtil.getColumnIndexOrThrow(_cursor, "instagram");
          final int _cursorIndexOfFacebook = CursorUtil.getColumnIndexOrThrow(_cursor, "facebook");
          final int _cursorIndexOfYoutube = CursorUtil.getColumnIndexOrThrow(_cursor, "youtube");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final long _tmpDateOfBirth;
            _tmpDateOfBirth = _cursor.getLong(_cursorIndexOfDateOfBirth);
            final Sex _tmpSex;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfSex)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfSex);
            }
            _tmpSex = __nivoraConverters.stringToSex(_tmp);
            final String _tmpGenderIdentity;
            if (_cursor.isNull(_cursorIndexOfGenderIdentity)) {
              _tmpGenderIdentity = null;
            } else {
              _tmpGenderIdentity = _cursor.getString(_cursorIndexOfGenderIdentity);
            }
            final double _tmpHeightCm;
            _tmpHeightCm = _cursor.getDouble(_cursorIndexOfHeightCm);
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final String _tmpState;
            if (_cursor.isNull(_cursorIndexOfState)) {
              _tmpState = null;
            } else {
              _tmpState = _cursor.getString(_cursorIndexOfState);
            }
            final String _tmpCity;
            if (_cursor.isNull(_cursorIndexOfCity)) {
              _tmpCity = null;
            } else {
              _tmpCity = _cursor.getString(_cursorIndexOfCity);
            }
            final FoodPreference _tmpFoodPreference;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfFoodPreference)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfFoodPreference);
            }
            _tmpFoodPreference = __nivoraConverters.stringToFoodPref(_tmp_1);
            final String _tmpAllergies;
            if (_cursor.isNull(_cursorIndexOfAllergies)) {
              _tmpAllergies = null;
            } else {
              _tmpAllergies = _cursor.getString(_cursorIndexOfAllergies);
            }
            final ActivityLevel _tmpActivityLevel;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfActivityLevel)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfActivityLevel);
            }
            _tmpActivityLevel = __nivoraConverters.stringToActivity(_tmp_2);
            final FitnessGoal _tmpFitnessGoal;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfFitnessGoal)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfFitnessGoal);
            }
            _tmpFitnessGoal = __nivoraConverters.stringToGoal(_tmp_3);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpAvatarUri;
            if (_cursor.isNull(_cursorIndexOfAvatarUri)) {
              _tmpAvatarUri = null;
            } else {
              _tmpAvatarUri = _cursor.getString(_cursorIndexOfAvatarUri);
            }
            final String _tmpWhatsapp;
            if (_cursor.isNull(_cursorIndexOfWhatsapp)) {
              _tmpWhatsapp = null;
            } else {
              _tmpWhatsapp = _cursor.getString(_cursorIndexOfWhatsapp);
            }
            final String _tmpInstagram;
            if (_cursor.isNull(_cursorIndexOfInstagram)) {
              _tmpInstagram = null;
            } else {
              _tmpInstagram = _cursor.getString(_cursorIndexOfInstagram);
            }
            final String _tmpFacebook;
            if (_cursor.isNull(_cursorIndexOfFacebook)) {
              _tmpFacebook = null;
            } else {
              _tmpFacebook = _cursor.getString(_cursorIndexOfFacebook);
            }
            final String _tmpYoutube;
            if (_cursor.isNull(_cursorIndexOfYoutube)) {
              _tmpYoutube = null;
            } else {
              _tmpYoutube = _cursor.getString(_cursorIndexOfYoutube);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpDateOfBirth,_tmpSex,_tmpGenderIdentity,_tmpHeightCm,_tmpCountry,_tmpState,_tmpCity,_tmpFoodPreference,_tmpAllergies,_tmpActivityLevel,_tmpFitnessGoal,_tmpCreatedAt,_tmpUpdatedAt,_tmpAvatarUri,_tmpWhatsapp,_tmpInstagram,_tmpFacebook,_tmpYoutube);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
