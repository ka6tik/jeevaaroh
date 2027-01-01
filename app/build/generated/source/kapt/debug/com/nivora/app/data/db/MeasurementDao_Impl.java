package com.nivora.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nivora.app.data.db.entities.MeasurementEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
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
public final class MeasurementDao_Impl implements MeasurementDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MeasurementEntity> __insertionAdapterOfMeasurementEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public MeasurementDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMeasurementEntity = new EntityInsertionAdapter<MeasurementEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `measurements` (`id`,`userId`,`weightKg`,`waistCm`,`hipCm`,`measuredAt`,`notes`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MeasurementEntity entity) {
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
        statement.bindDouble(3, entity.getWeightKg());
        if (entity.getWaistCm() == null) {
          statement.bindNull(4);
        } else {
          statement.bindDouble(4, entity.getWaistCm());
        }
        if (entity.getHipCm() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getHipCm());
        }
        statement.bindLong(6, entity.getMeasuredAt());
        if (entity.getNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotes());
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM measurements WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final MeasurementEntity measurement,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMeasurementEntity.insert(measurement);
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
  public Flow<List<MeasurementEntity>> observeForUser(final String userId) {
    final String _sql = "SELECT * FROM measurements WHERE userId = ? ORDER BY measuredAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"measurements"}, new Callable<List<MeasurementEntity>>() {
      @Override
      @NonNull
      public List<MeasurementEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfWaistCm = CursorUtil.getColumnIndexOrThrow(_cursor, "waistCm");
          final int _cursorIndexOfHipCm = CursorUtil.getColumnIndexOrThrow(_cursor, "hipCm");
          final int _cursorIndexOfMeasuredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "measuredAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<MeasurementEntity> _result = new ArrayList<MeasurementEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MeasurementEntity _item;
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
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final Double _tmpWaistCm;
            if (_cursor.isNull(_cursorIndexOfWaistCm)) {
              _tmpWaistCm = null;
            } else {
              _tmpWaistCm = _cursor.getDouble(_cursorIndexOfWaistCm);
            }
            final Double _tmpHipCm;
            if (_cursor.isNull(_cursorIndexOfHipCm)) {
              _tmpHipCm = null;
            } else {
              _tmpHipCm = _cursor.getDouble(_cursorIndexOfHipCm);
            }
            final long _tmpMeasuredAt;
            _tmpMeasuredAt = _cursor.getLong(_cursorIndexOfMeasuredAt);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new MeasurementEntity(_tmpId,_tmpUserId,_tmpWeightKg,_tmpWaistCm,_tmpHipCm,_tmpMeasuredAt,_tmpNotes);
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
  public Object getLatestForUser(final String userId,
      final Continuation<? super MeasurementEntity> $completion) {
    final String _sql = "SELECT * FROM measurements WHERE userId = ? ORDER BY measuredAt DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<MeasurementEntity>() {
      @Override
      @Nullable
      public MeasurementEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfWaistCm = CursorUtil.getColumnIndexOrThrow(_cursor, "waistCm");
          final int _cursorIndexOfHipCm = CursorUtil.getColumnIndexOrThrow(_cursor, "hipCm");
          final int _cursorIndexOfMeasuredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "measuredAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final MeasurementEntity _result;
          if (_cursor.moveToFirst()) {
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
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final Double _tmpWaistCm;
            if (_cursor.isNull(_cursorIndexOfWaistCm)) {
              _tmpWaistCm = null;
            } else {
              _tmpWaistCm = _cursor.getDouble(_cursorIndexOfWaistCm);
            }
            final Double _tmpHipCm;
            if (_cursor.isNull(_cursorIndexOfHipCm)) {
              _tmpHipCm = null;
            } else {
              _tmpHipCm = _cursor.getDouble(_cursorIndexOfHipCm);
            }
            final long _tmpMeasuredAt;
            _tmpMeasuredAt = _cursor.getLong(_cursorIndexOfMeasuredAt);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result = new MeasurementEntity(_tmpId,_tmpUserId,_tmpWeightKg,_tmpWaistCm,_tmpHipCm,_tmpMeasuredAt,_tmpNotes);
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

  @Override
  public Object getAllForUser(final String userId,
      final Continuation<? super List<MeasurementEntity>> $completion) {
    final String _sql = "SELECT * FROM measurements WHERE userId = ? ORDER BY measuredAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<MeasurementEntity>>() {
      @Override
      @NonNull
      public List<MeasurementEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfWaistCm = CursorUtil.getColumnIndexOrThrow(_cursor, "waistCm");
          final int _cursorIndexOfHipCm = CursorUtil.getColumnIndexOrThrow(_cursor, "hipCm");
          final int _cursorIndexOfMeasuredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "measuredAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<MeasurementEntity> _result = new ArrayList<MeasurementEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MeasurementEntity _item;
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
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final Double _tmpWaistCm;
            if (_cursor.isNull(_cursorIndexOfWaistCm)) {
              _tmpWaistCm = null;
            } else {
              _tmpWaistCm = _cursor.getDouble(_cursorIndexOfWaistCm);
            }
            final Double _tmpHipCm;
            if (_cursor.isNull(_cursorIndexOfHipCm)) {
              _tmpHipCm = null;
            } else {
              _tmpHipCm = _cursor.getDouble(_cursorIndexOfHipCm);
            }
            final long _tmpMeasuredAt;
            _tmpMeasuredAt = _cursor.getLong(_cursorIndexOfMeasuredAt);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new MeasurementEntity(_tmpId,_tmpUserId,_tmpWeightKg,_tmpWaistCm,_tmpHipCm,_tmpMeasuredAt,_tmpNotes);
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
