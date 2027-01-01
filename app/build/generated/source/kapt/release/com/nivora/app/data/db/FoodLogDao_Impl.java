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
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nivora.app.data.db.entities.FoodLogEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class FoodLogDao_Impl implements FoodLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FoodLogEntity> __insertionAdapterOfFoodLogEntity;

  private final EntityDeletionOrUpdateAdapter<FoodLogEntity> __deletionAdapterOfFoodLogEntity;

  public FoodLogDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFoodLogEntity = new EntityInsertionAdapter<FoodLogEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `food_logs` (`id`,`userId`,`foodItemId`,`foodName`,`mealType`,`servings`,`servingSizeG`,`caloriesKcal`,`proteinG`,`carbsG`,`fatG`,`fibreG`,`loggedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FoodLogEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUserId());
        }
        if (entity.getFoodItemId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getFoodItemId());
        }
        if (entity.getFoodName() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getFoodName());
        }
        if (entity.getMealType() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getMealType());
        }
        statement.bindDouble(6, entity.getServings());
        statement.bindDouble(7, entity.getServingSizeG());
        statement.bindDouble(8, entity.getCaloriesKcal());
        statement.bindDouble(9, entity.getProteinG());
        statement.bindDouble(10, entity.getCarbsG());
        statement.bindDouble(11, entity.getFatG());
        statement.bindDouble(12, entity.getFibreG());
        statement.bindLong(13, entity.getLoggedAt());
      }
    };
    this.__deletionAdapterOfFoodLogEntity = new EntityDeletionOrUpdateAdapter<FoodLogEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `food_logs` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FoodLogEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
      }
    };
  }

  @Override
  public Object insert(final FoodLogEntity log, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFoodLogEntity.insert(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final FoodLogEntity log, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfFoodLogEntity.handle(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<FoodLogEntity>> logsForDay(final String uid, final long startMs,
      final long endMs) {
    final String _sql = "SELECT * FROM food_logs WHERE userId = ? AND loggedAt >= ? AND loggedAt < ? ORDER BY loggedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, startMs);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endMs);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_logs"}, new Callable<List<FoodLogEntity>>() {
      @Override
      @NonNull
      public List<FoodLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFoodItemId = CursorUtil.getColumnIndexOrThrow(_cursor, "foodItemId");
          final int _cursorIndexOfFoodName = CursorUtil.getColumnIndexOrThrow(_cursor, "foodName");
          final int _cursorIndexOfMealType = CursorUtil.getColumnIndexOrThrow(_cursor, "mealType");
          final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
          final int _cursorIndexOfServingSizeG = CursorUtil.getColumnIndexOrThrow(_cursor, "servingSizeG");
          final int _cursorIndexOfCaloriesKcal = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesKcal");
          final int _cursorIndexOfProteinG = CursorUtil.getColumnIndexOrThrow(_cursor, "proteinG");
          final int _cursorIndexOfCarbsG = CursorUtil.getColumnIndexOrThrow(_cursor, "carbsG");
          final int _cursorIndexOfFatG = CursorUtil.getColumnIndexOrThrow(_cursor, "fatG");
          final int _cursorIndexOfFibreG = CursorUtil.getColumnIndexOrThrow(_cursor, "fibreG");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final List<FoodLogEntity> _result = new ArrayList<FoodLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FoodLogEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpFoodItemId;
            if (_cursor.isNull(_cursorIndexOfFoodItemId)) {
              _tmpFoodItemId = null;
            } else {
              _tmpFoodItemId = _cursor.getString(_cursorIndexOfFoodItemId);
            }
            final String _tmpFoodName;
            if (_cursor.isNull(_cursorIndexOfFoodName)) {
              _tmpFoodName = null;
            } else {
              _tmpFoodName = _cursor.getString(_cursorIndexOfFoodName);
            }
            final String _tmpMealType;
            if (_cursor.isNull(_cursorIndexOfMealType)) {
              _tmpMealType = null;
            } else {
              _tmpMealType = _cursor.getString(_cursorIndexOfMealType);
            }
            final float _tmpServings;
            _tmpServings = _cursor.getFloat(_cursorIndexOfServings);
            final float _tmpServingSizeG;
            _tmpServingSizeG = _cursor.getFloat(_cursorIndexOfServingSizeG);
            final float _tmpCaloriesKcal;
            _tmpCaloriesKcal = _cursor.getFloat(_cursorIndexOfCaloriesKcal);
            final float _tmpProteinG;
            _tmpProteinG = _cursor.getFloat(_cursorIndexOfProteinG);
            final float _tmpCarbsG;
            _tmpCarbsG = _cursor.getFloat(_cursorIndexOfCarbsG);
            final float _tmpFatG;
            _tmpFatG = _cursor.getFloat(_cursorIndexOfFatG);
            final float _tmpFibreG;
            _tmpFibreG = _cursor.getFloat(_cursorIndexOfFibreG);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            _item = new FoodLogEntity(_tmpId,_tmpUserId,_tmpFoodItemId,_tmpFoodName,_tmpMealType,_tmpServings,_tmpServingSizeG,_tmpCaloriesKcal,_tmpProteinG,_tmpCarbsG,_tmpFatG,_tmpFibreG,_tmpLoggedAt);
            _result.add(_item);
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
  public Flow<Float> totalCalories(final String uid, final long s, final long e) {
    final String _sql = "SELECT SUM(caloriesKcal) FROM food_logs WHERE userId = ? AND loggedAt >= ? AND loggedAt < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, s);
    _argIndex = 3;
    _statement.bindLong(_argIndex, e);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_logs"}, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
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
  public Flow<Float> totalProtein(final String uid, final long s, final long e) {
    final String _sql = "SELECT SUM(proteinG) FROM food_logs WHERE userId = ? AND loggedAt >= ? AND loggedAt < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, s);
    _argIndex = 3;
    _statement.bindLong(_argIndex, e);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_logs"}, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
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
  public Flow<Float> totalCarbs(final String uid, final long s, final long e) {
    final String _sql = "SELECT SUM(carbsG) FROM food_logs WHERE userId = ? AND loggedAt >= ? AND loggedAt < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, s);
    _argIndex = 3;
    _statement.bindLong(_argIndex, e);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_logs"}, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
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
  public Flow<Float> totalFat(final String uid, final long s, final long e) {
    final String _sql = "SELECT SUM(fatG) FROM food_logs WHERE userId = ? AND loggedAt >= ? AND loggedAt < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, s);
    _argIndex = 3;
    _statement.bindLong(_argIndex, e);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_logs"}, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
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
  public Flow<Float> totalFibre(final String uid, final long s, final long e) {
    final String _sql = "SELECT SUM(fibreG) FROM food_logs WHERE userId = ? AND loggedAt >= ? AND loggedAt < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    _argIndex = 2;
    _statement.bindLong(_argIndex, s);
    _argIndex = 3;
    _statement.bindLong(_argIndex, e);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_logs"}, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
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
  public Object getAllForUser(final String uid,
      final Continuation<? super List<FoodLogEntity>> $completion) {
    final String _sql = "SELECT * FROM food_logs WHERE userId = ? ORDER BY loggedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<FoodLogEntity>>() {
      @Override
      @NonNull
      public List<FoodLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFoodItemId = CursorUtil.getColumnIndexOrThrow(_cursor, "foodItemId");
          final int _cursorIndexOfFoodName = CursorUtil.getColumnIndexOrThrow(_cursor, "foodName");
          final int _cursorIndexOfMealType = CursorUtil.getColumnIndexOrThrow(_cursor, "mealType");
          final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
          final int _cursorIndexOfServingSizeG = CursorUtil.getColumnIndexOrThrow(_cursor, "servingSizeG");
          final int _cursorIndexOfCaloriesKcal = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesKcal");
          final int _cursorIndexOfProteinG = CursorUtil.getColumnIndexOrThrow(_cursor, "proteinG");
          final int _cursorIndexOfCarbsG = CursorUtil.getColumnIndexOrThrow(_cursor, "carbsG");
          final int _cursorIndexOfFatG = CursorUtil.getColumnIndexOrThrow(_cursor, "fatG");
          final int _cursorIndexOfFibreG = CursorUtil.getColumnIndexOrThrow(_cursor, "fibreG");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final List<FoodLogEntity> _result = new ArrayList<FoodLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FoodLogEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpFoodItemId;
            if (_cursor.isNull(_cursorIndexOfFoodItemId)) {
              _tmpFoodItemId = null;
            } else {
              _tmpFoodItemId = _cursor.getString(_cursorIndexOfFoodItemId);
            }
            final String _tmpFoodName;
            if (_cursor.isNull(_cursorIndexOfFoodName)) {
              _tmpFoodName = null;
            } else {
              _tmpFoodName = _cursor.getString(_cursorIndexOfFoodName);
            }
            final String _tmpMealType;
            if (_cursor.isNull(_cursorIndexOfMealType)) {
              _tmpMealType = null;
            } else {
              _tmpMealType = _cursor.getString(_cursorIndexOfMealType);
            }
            final float _tmpServings;
            _tmpServings = _cursor.getFloat(_cursorIndexOfServings);
            final float _tmpServingSizeG;
            _tmpServingSizeG = _cursor.getFloat(_cursorIndexOfServingSizeG);
            final float _tmpCaloriesKcal;
            _tmpCaloriesKcal = _cursor.getFloat(_cursorIndexOfCaloriesKcal);
            final float _tmpProteinG;
            _tmpProteinG = _cursor.getFloat(_cursorIndexOfProteinG);
            final float _tmpCarbsG;
            _tmpCarbsG = _cursor.getFloat(_cursorIndexOfCarbsG);
            final float _tmpFatG;
            _tmpFatG = _cursor.getFloat(_cursorIndexOfFatG);
            final float _tmpFibreG;
            _tmpFibreG = _cursor.getFloat(_cursorIndexOfFibreG);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            _item = new FoodLogEntity(_tmpId,_tmpUserId,_tmpFoodItemId,_tmpFoodName,_tmpMealType,_tmpServings,_tmpServingSizeG,_tmpCaloriesKcal,_tmpProteinG,_tmpCarbsG,_tmpFatG,_tmpFibreG,_tmpLoggedAt);
            _result.add(_item);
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
