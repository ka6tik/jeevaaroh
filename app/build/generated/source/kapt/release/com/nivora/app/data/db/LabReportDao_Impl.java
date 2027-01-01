package com.nivora.app.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nivora.app.data.db.entities.LabBiomarkerEntity;
import com.nivora.app.data.db.entities.LabReportEntity;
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
public final class LabReportDao_Impl implements LabReportDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LabReportEntity> __insertionAdapterOfLabReportEntity;

  private final EntityInsertionAdapter<LabBiomarkerEntity> __insertionAdapterOfLabBiomarkerEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteReport;

  public LabReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLabReportEntity = new EntityInsertionAdapter<LabReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `lab_reports` (`id`,`userId`,`reportName`,`reportDateMs`,`labName`,`uploadedAtMs`,`localFilePath`,`ocrText`,`status`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LabReportEntity entity) {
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
        if (entity.getReportName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getReportName());
        }
        statement.bindLong(4, entity.getReportDateMs());
        if (entity.getLabName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getLabName());
        }
        statement.bindLong(6, entity.getUploadedAtMs());
        if (entity.getLocalFilePath() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getLocalFilePath());
        }
        if (entity.getOcrText() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getOcrText());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getStatus());
        }
      }
    };
    this.__insertionAdapterOfLabBiomarkerEntity = new EntityInsertionAdapter<LabBiomarkerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `lab_biomarkers` (`id`,`reportId`,`name`,`value`,`unit`,`refLow`,`refHigh`,`status`,`interpretation`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LabBiomarkerEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getReportId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getReportId());
        }
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getName());
        }
        statement.bindDouble(4, entity.getValue());
        if (entity.getUnit() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getUnit());
        }
        if (entity.getRefLow() == null) {
          statement.bindNull(6);
        } else {
          statement.bindDouble(6, entity.getRefLow());
        }
        if (entity.getRefHigh() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getRefHigh());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getStatus());
        }
        if (entity.getInterpretation() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getInterpretation());
        }
      }
    };
    this.__preparedStmtOfDeleteReport = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM lab_reports WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertReport(final LabReportEntity report,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLabReportEntity.insert(report);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertBiomarkers(final List<LabBiomarkerEntity> markers,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLabBiomarkerEntity.insert(markers);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteReport(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteReport.acquire();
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
          __preparedStmtOfDeleteReport.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<LabReportEntity>> reportsForUser(final String userId) {
    final String _sql = "SELECT * FROM lab_reports WHERE userId = ? ORDER BY reportDateMs DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"lab_reports"}, new Callable<List<LabReportEntity>>() {
      @Override
      @NonNull
      public List<LabReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfReportName = CursorUtil.getColumnIndexOrThrow(_cursor, "reportName");
          final int _cursorIndexOfReportDateMs = CursorUtil.getColumnIndexOrThrow(_cursor, "reportDateMs");
          final int _cursorIndexOfLabName = CursorUtil.getColumnIndexOrThrow(_cursor, "labName");
          final int _cursorIndexOfUploadedAtMs = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadedAtMs");
          final int _cursorIndexOfLocalFilePath = CursorUtil.getColumnIndexOrThrow(_cursor, "localFilePath");
          final int _cursorIndexOfOcrText = CursorUtil.getColumnIndexOrThrow(_cursor, "ocrText");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<LabReportEntity> _result = new ArrayList<LabReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LabReportEntity _item;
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
            final String _tmpReportName;
            if (_cursor.isNull(_cursorIndexOfReportName)) {
              _tmpReportName = null;
            } else {
              _tmpReportName = _cursor.getString(_cursorIndexOfReportName);
            }
            final long _tmpReportDateMs;
            _tmpReportDateMs = _cursor.getLong(_cursorIndexOfReportDateMs);
            final String _tmpLabName;
            if (_cursor.isNull(_cursorIndexOfLabName)) {
              _tmpLabName = null;
            } else {
              _tmpLabName = _cursor.getString(_cursorIndexOfLabName);
            }
            final long _tmpUploadedAtMs;
            _tmpUploadedAtMs = _cursor.getLong(_cursorIndexOfUploadedAtMs);
            final String _tmpLocalFilePath;
            if (_cursor.isNull(_cursorIndexOfLocalFilePath)) {
              _tmpLocalFilePath = null;
            } else {
              _tmpLocalFilePath = _cursor.getString(_cursorIndexOfLocalFilePath);
            }
            final String _tmpOcrText;
            if (_cursor.isNull(_cursorIndexOfOcrText)) {
              _tmpOcrText = null;
            } else {
              _tmpOcrText = _cursor.getString(_cursorIndexOfOcrText);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item = new LabReportEntity(_tmpId,_tmpUserId,_tmpReportName,_tmpReportDateMs,_tmpLabName,_tmpUploadedAtMs,_tmpLocalFilePath,_tmpOcrText,_tmpStatus);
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
  public Flow<List<LabBiomarkerEntity>> biomarkersForReport(final String reportId) {
    final String _sql = "SELECT * FROM lab_biomarkers WHERE reportId = ? ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (reportId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, reportId);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"lab_biomarkers"}, new Callable<List<LabBiomarkerEntity>>() {
      @Override
      @NonNull
      public List<LabBiomarkerEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfReportId = CursorUtil.getColumnIndexOrThrow(_cursor, "reportId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfValue = CursorUtil.getColumnIndexOrThrow(_cursor, "value");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfRefLow = CursorUtil.getColumnIndexOrThrow(_cursor, "refLow");
          final int _cursorIndexOfRefHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "refHigh");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfInterpretation = CursorUtil.getColumnIndexOrThrow(_cursor, "interpretation");
          final List<LabBiomarkerEntity> _result = new ArrayList<LabBiomarkerEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LabBiomarkerEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpReportId;
            if (_cursor.isNull(_cursorIndexOfReportId)) {
              _tmpReportId = null;
            } else {
              _tmpReportId = _cursor.getString(_cursorIndexOfReportId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final double _tmpValue;
            _tmpValue = _cursor.getDouble(_cursorIndexOfValue);
            final String _tmpUnit;
            if (_cursor.isNull(_cursorIndexOfUnit)) {
              _tmpUnit = null;
            } else {
              _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            }
            final Double _tmpRefLow;
            if (_cursor.isNull(_cursorIndexOfRefLow)) {
              _tmpRefLow = null;
            } else {
              _tmpRefLow = _cursor.getDouble(_cursorIndexOfRefLow);
            }
            final Double _tmpRefHigh;
            if (_cursor.isNull(_cursorIndexOfRefHigh)) {
              _tmpRefHigh = null;
            } else {
              _tmpRefHigh = _cursor.getDouble(_cursorIndexOfRefHigh);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpInterpretation;
            if (_cursor.isNull(_cursorIndexOfInterpretation)) {
              _tmpInterpretation = null;
            } else {
              _tmpInterpretation = _cursor.getString(_cursorIndexOfInterpretation);
            }
            _item = new LabBiomarkerEntity(_tmpId,_tmpReportId,_tmpName,_tmpValue,_tmpUnit,_tmpRefLow,_tmpRefHigh,_tmpStatus,_tmpInterpretation);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
