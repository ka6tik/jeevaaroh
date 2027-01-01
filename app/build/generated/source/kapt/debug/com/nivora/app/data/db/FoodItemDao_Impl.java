package com.nivora.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nivora.app.data.db.entities.FoodItemEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class FoodItemDao_Impl implements FoodItemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FoodItemEntity> __insertionAdapterOfFoodItemEntity;

  public FoodItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFoodItemEntity = new EntityInsertionAdapter<FoodItemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `food_items` (`id`,`nameEn`,`nameHi`,`category`,`region`,`caloriesPer100g`,`proteinPer100g`,`carbsPer100g`,`fatPer100g`,`fibrePer100g`,`servingSizeG`,`servingName`,`isUserAdded`,`source`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FoodItemEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getNameEn() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNameEn());
        }
        if (entity.getNameHi() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getNameHi());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCategory());
        }
        if (entity.getRegion() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getRegion());
        }
        statement.bindDouble(6, entity.getCaloriesPer100g());
        statement.bindDouble(7, entity.getProteinPer100g());
        statement.bindDouble(8, entity.getCarbsPer100g());
        statement.bindDouble(9, entity.getFatPer100g());
        statement.bindDouble(10, entity.getFibrePer100g());
        statement.bindDouble(11, entity.getServingSizeG());
        if (entity.getServingName() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getServingName());
        }
        final int _tmp = entity.isUserAdded() ? 1 : 0;
        statement.bindLong(13, _tmp);
        if (entity.getSource() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getSource());
        }
      }
    };
  }

  @Override
  public Object insertAll(final List<FoodItemEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFoodItemEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<FoodItemEntity>> search(final String q) {
    final String _sql = "SELECT * FROM food_items WHERE nameEn LIKE '%' || ? || '%' OR nameHi LIKE '%' || ? || '%' ORDER BY nameEn LIMIT 50";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (q == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, q);
    }
    _argIndex = 2;
    if (q == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, q);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_items"}, new Callable<List<FoodItemEntity>>() {
      @Override
      @NonNull
      public List<FoodItemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNameEn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameEn");
          final int _cursorIndexOfNameHi = CursorUtil.getColumnIndexOrThrow(_cursor, "nameHi");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfCaloriesPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesPer100g");
          final int _cursorIndexOfProteinPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "proteinPer100g");
          final int _cursorIndexOfCarbsPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "carbsPer100g");
          final int _cursorIndexOfFatPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "fatPer100g");
          final int _cursorIndexOfFibrePer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "fibrePer100g");
          final int _cursorIndexOfServingSizeG = CursorUtil.getColumnIndexOrThrow(_cursor, "servingSizeG");
          final int _cursorIndexOfServingName = CursorUtil.getColumnIndexOrThrow(_cursor, "servingName");
          final int _cursorIndexOfIsUserAdded = CursorUtil.getColumnIndexOrThrow(_cursor, "isUserAdded");
          final int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
          final List<FoodItemEntity> _result = new ArrayList<FoodItemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FoodItemEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpNameEn;
            if (_cursor.isNull(_cursorIndexOfNameEn)) {
              _tmpNameEn = null;
            } else {
              _tmpNameEn = _cursor.getString(_cursorIndexOfNameEn);
            }
            final String _tmpNameHi;
            if (_cursor.isNull(_cursorIndexOfNameHi)) {
              _tmpNameHi = null;
            } else {
              _tmpNameHi = _cursor.getString(_cursorIndexOfNameHi);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpRegion;
            if (_cursor.isNull(_cursorIndexOfRegion)) {
              _tmpRegion = null;
            } else {
              _tmpRegion = _cursor.getString(_cursorIndexOfRegion);
            }
            final float _tmpCaloriesPer100g;
            _tmpCaloriesPer100g = _cursor.getFloat(_cursorIndexOfCaloriesPer100g);
            final float _tmpProteinPer100g;
            _tmpProteinPer100g = _cursor.getFloat(_cursorIndexOfProteinPer100g);
            final float _tmpCarbsPer100g;
            _tmpCarbsPer100g = _cursor.getFloat(_cursorIndexOfCarbsPer100g);
            final float _tmpFatPer100g;
            _tmpFatPer100g = _cursor.getFloat(_cursorIndexOfFatPer100g);
            final float _tmpFibrePer100g;
            _tmpFibrePer100g = _cursor.getFloat(_cursorIndexOfFibrePer100g);
            final float _tmpServingSizeG;
            _tmpServingSizeG = _cursor.getFloat(_cursorIndexOfServingSizeG);
            final String _tmpServingName;
            if (_cursor.isNull(_cursorIndexOfServingName)) {
              _tmpServingName = null;
            } else {
              _tmpServingName = _cursor.getString(_cursorIndexOfServingName);
            }
            final boolean _tmpIsUserAdded;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsUserAdded);
            _tmpIsUserAdded = _tmp != 0;
            final String _tmpSource;
            if (_cursor.isNull(_cursorIndexOfSource)) {
              _tmpSource = null;
            } else {
              _tmpSource = _cursor.getString(_cursorIndexOfSource);
            }
            _item = new FoodItemEntity(_tmpId,_tmpNameEn,_tmpNameHi,_tmpCategory,_tmpRegion,_tmpCaloriesPer100g,_tmpProteinPer100g,_tmpCarbsPer100g,_tmpFatPer100g,_tmpFibrePer100g,_tmpServingSizeG,_tmpServingName,_tmpIsUserAdded,_tmpSource);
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
  public Flow<List<FoodItemEntity>> byCategory(final String cat) {
    final String _sql = "SELECT * FROM food_items WHERE category = ? ORDER BY nameEn";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (cat == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, cat);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"food_items"}, new Callable<List<FoodItemEntity>>() {
      @Override
      @NonNull
      public List<FoodItemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNameEn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameEn");
          final int _cursorIndexOfNameHi = CursorUtil.getColumnIndexOrThrow(_cursor, "nameHi");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfCaloriesPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "caloriesPer100g");
          final int _cursorIndexOfProteinPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "proteinPer100g");
          final int _cursorIndexOfCarbsPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "carbsPer100g");
          final int _cursorIndexOfFatPer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "fatPer100g");
          final int _cursorIndexOfFibrePer100g = CursorUtil.getColumnIndexOrThrow(_cursor, "fibrePer100g");
          final int _cursorIndexOfServingSizeG = CursorUtil.getColumnIndexOrThrow(_cursor, "servingSizeG");
          final int _cursorIndexOfServingName = CursorUtil.getColumnIndexOrThrow(_cursor, "servingName");
          final int _cursorIndexOfIsUserAdded = CursorUtil.getColumnIndexOrThrow(_cursor, "isUserAdded");
          final int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
          final List<FoodItemEntity> _result = new ArrayList<FoodItemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FoodItemEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpNameEn;
            if (_cursor.isNull(_cursorIndexOfNameEn)) {
              _tmpNameEn = null;
            } else {
              _tmpNameEn = _cursor.getString(_cursorIndexOfNameEn);
            }
            final String _tmpNameHi;
            if (_cursor.isNull(_cursorIndexOfNameHi)) {
              _tmpNameHi = null;
            } else {
              _tmpNameHi = _cursor.getString(_cursorIndexOfNameHi);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpRegion;
            if (_cursor.isNull(_cursorIndexOfRegion)) {
              _tmpRegion = null;
            } else {
              _tmpRegion = _cursor.getString(_cursorIndexOfRegion);
            }
            final float _tmpCaloriesPer100g;
            _tmpCaloriesPer100g = _cursor.getFloat(_cursorIndexOfCaloriesPer100g);
            final float _tmpProteinPer100g;
            _tmpProteinPer100g = _cursor.getFloat(_cursorIndexOfProteinPer100g);
            final float _tmpCarbsPer100g;
            _tmpCarbsPer100g = _cursor.getFloat(_cursorIndexOfCarbsPer100g);
            final float _tmpFatPer100g;
            _tmpFatPer100g = _cursor.getFloat(_cursorIndexOfFatPer100g);
            final float _tmpFibrePer100g;
            _tmpFibrePer100g = _cursor.getFloat(_cursorIndexOfFibrePer100g);
            final float _tmpServingSizeG;
            _tmpServingSizeG = _cursor.getFloat(_cursorIndexOfServingSizeG);
            final String _tmpServingName;
            if (_cursor.isNull(_cursorIndexOfServingName)) {
              _tmpServingName = null;
            } else {
              _tmpServingName = _cursor.getString(_cursorIndexOfServingName);
            }
            final boolean _tmpIsUserAdded;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsUserAdded);
            _tmpIsUserAdded = _tmp != 0;
            final String _tmpSource;
            if (_cursor.isNull(_cursorIndexOfSource)) {
              _tmpSource = null;
            } else {
              _tmpSource = _cursor.getString(_cursorIndexOfSource);
            }
            _item = new FoodItemEntity(_tmpId,_tmpNameEn,_tmpNameHi,_tmpCategory,_tmpRegion,_tmpCaloriesPer100g,_tmpProteinPer100g,_tmpCarbsPer100g,_tmpFatPer100g,_tmpFibrePer100g,_tmpServingSizeG,_tmpServingName,_tmpIsUserAdded,_tmpSource);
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
  public Object seedCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM food_items WHERE isUserAdded = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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
