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
import com.nivora.app.data.db.entities.DoctorEntity;
import java.lang.Class;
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
public final class DoctorDao_Impl implements DoctorDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DoctorEntity> __insertionAdapterOfDoctorEntity;

  private final SharedSQLiteStatement __preparedStmtOfSetFavorite;

  public DoctorDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDoctorEntity = new EntityInsertionAdapter<DoctorEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `doctors` (`id`,`name`,`specialty`,`clinicName`,`city`,`phone`,`isVerified`,`rating`,`reviewCount`,`consultationFee`,`availableOnline`,`languages`,`isFavorite`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DoctorEntity entity) {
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
        if (entity.getSpecialty() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSpecialty());
        }
        if (entity.getClinicName() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getClinicName());
        }
        if (entity.getCity() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCity());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPhone());
        }
        final int _tmp = entity.isVerified() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindDouble(8, entity.getRating());
        statement.bindLong(9, entity.getReviewCount());
        statement.bindLong(10, entity.getConsultationFee());
        final int _tmp_1 = entity.getAvailableOnline() ? 1 : 0;
        statement.bindLong(11, _tmp_1);
        if (entity.getLanguages() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getLanguages());
        }
        final int _tmp_2 = entity.isFavorite() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
      }
    };
    this.__preparedStmtOfSetFavorite = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE doctors SET isFavorite = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<DoctorEntity> doctors,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDoctorEntity.insert(doctors);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object setFavorite(final String id, final boolean fav,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetFavorite.acquire();
        int _argIndex = 1;
        final int _tmp = fav ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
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
          __preparedStmtOfSetFavorite.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<DoctorEntity>> searchByCity(final String city) {
    final String _sql = "SELECT * FROM doctors WHERE city LIKE '%' || ? || '%' OR ? = '' ORDER BY rating DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (city == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, city);
    }
    _argIndex = 2;
    if (city == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, city);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"doctors"}, new Callable<List<DoctorEntity>>() {
      @Override
      @NonNull
      public List<DoctorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecialty = CursorUtil.getColumnIndexOrThrow(_cursor, "specialty");
          final int _cursorIndexOfClinicName = CursorUtil.getColumnIndexOrThrow(_cursor, "clinicName");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfConsultationFee = CursorUtil.getColumnIndexOrThrow(_cursor, "consultationFee");
          final int _cursorIndexOfAvailableOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "availableOnline");
          final int _cursorIndexOfLanguages = CursorUtil.getColumnIndexOrThrow(_cursor, "languages");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final List<DoctorEntity> _result = new ArrayList<DoctorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DoctorEntity _item;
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
            final String _tmpSpecialty;
            if (_cursor.isNull(_cursorIndexOfSpecialty)) {
              _tmpSpecialty = null;
            } else {
              _tmpSpecialty = _cursor.getString(_cursorIndexOfSpecialty);
            }
            final String _tmpClinicName;
            if (_cursor.isNull(_cursorIndexOfClinicName)) {
              _tmpClinicName = null;
            } else {
              _tmpClinicName = _cursor.getString(_cursorIndexOfClinicName);
            }
            final String _tmpCity;
            if (_cursor.isNull(_cursorIndexOfCity)) {
              _tmpCity = null;
            } else {
              _tmpCity = _cursor.getString(_cursorIndexOfCity);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final int _tmpConsultationFee;
            _tmpConsultationFee = _cursor.getInt(_cursorIndexOfConsultationFee);
            final boolean _tmpAvailableOnline;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAvailableOnline);
            _tmpAvailableOnline = _tmp_1 != 0;
            final String _tmpLanguages;
            if (_cursor.isNull(_cursorIndexOfLanguages)) {
              _tmpLanguages = null;
            } else {
              _tmpLanguages = _cursor.getString(_cursorIndexOfLanguages);
            }
            final boolean _tmpIsFavorite;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_2 != 0;
            _item = new DoctorEntity(_tmpId,_tmpName,_tmpSpecialty,_tmpClinicName,_tmpCity,_tmpPhone,_tmpIsVerified,_tmpRating,_tmpReviewCount,_tmpConsultationFee,_tmpAvailableOnline,_tmpLanguages,_tmpIsFavorite);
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
  public Flow<List<DoctorEntity>> searchBySpecialty(final String spec) {
    final String _sql = "SELECT * FROM doctors WHERE specialty LIKE '%' || ? || '%' ORDER BY rating DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (spec == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, spec);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"doctors"}, new Callable<List<DoctorEntity>>() {
      @Override
      @NonNull
      public List<DoctorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecialty = CursorUtil.getColumnIndexOrThrow(_cursor, "specialty");
          final int _cursorIndexOfClinicName = CursorUtil.getColumnIndexOrThrow(_cursor, "clinicName");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfConsultationFee = CursorUtil.getColumnIndexOrThrow(_cursor, "consultationFee");
          final int _cursorIndexOfAvailableOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "availableOnline");
          final int _cursorIndexOfLanguages = CursorUtil.getColumnIndexOrThrow(_cursor, "languages");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final List<DoctorEntity> _result = new ArrayList<DoctorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DoctorEntity _item;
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
            final String _tmpSpecialty;
            if (_cursor.isNull(_cursorIndexOfSpecialty)) {
              _tmpSpecialty = null;
            } else {
              _tmpSpecialty = _cursor.getString(_cursorIndexOfSpecialty);
            }
            final String _tmpClinicName;
            if (_cursor.isNull(_cursorIndexOfClinicName)) {
              _tmpClinicName = null;
            } else {
              _tmpClinicName = _cursor.getString(_cursorIndexOfClinicName);
            }
            final String _tmpCity;
            if (_cursor.isNull(_cursorIndexOfCity)) {
              _tmpCity = null;
            } else {
              _tmpCity = _cursor.getString(_cursorIndexOfCity);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final int _tmpConsultationFee;
            _tmpConsultationFee = _cursor.getInt(_cursorIndexOfConsultationFee);
            final boolean _tmpAvailableOnline;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAvailableOnline);
            _tmpAvailableOnline = _tmp_1 != 0;
            final String _tmpLanguages;
            if (_cursor.isNull(_cursorIndexOfLanguages)) {
              _tmpLanguages = null;
            } else {
              _tmpLanguages = _cursor.getString(_cursorIndexOfLanguages);
            }
            final boolean _tmpIsFavorite;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_2 != 0;
            _item = new DoctorEntity(_tmpId,_tmpName,_tmpSpecialty,_tmpClinicName,_tmpCity,_tmpPhone,_tmpIsVerified,_tmpRating,_tmpReviewCount,_tmpConsultationFee,_tmpAvailableOnline,_tmpLanguages,_tmpIsFavorite);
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
  public Flow<List<DoctorEntity>> favorites() {
    final String _sql = "SELECT * FROM doctors WHERE isFavorite = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"doctors"}, new Callable<List<DoctorEntity>>() {
      @Override
      @NonNull
      public List<DoctorEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecialty = CursorUtil.getColumnIndexOrThrow(_cursor, "specialty");
          final int _cursorIndexOfClinicName = CursorUtil.getColumnIndexOrThrow(_cursor, "clinicName");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfConsultationFee = CursorUtil.getColumnIndexOrThrow(_cursor, "consultationFee");
          final int _cursorIndexOfAvailableOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "availableOnline");
          final int _cursorIndexOfLanguages = CursorUtil.getColumnIndexOrThrow(_cursor, "languages");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final List<DoctorEntity> _result = new ArrayList<DoctorEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DoctorEntity _item;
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
            final String _tmpSpecialty;
            if (_cursor.isNull(_cursorIndexOfSpecialty)) {
              _tmpSpecialty = null;
            } else {
              _tmpSpecialty = _cursor.getString(_cursorIndexOfSpecialty);
            }
            final String _tmpClinicName;
            if (_cursor.isNull(_cursorIndexOfClinicName)) {
              _tmpClinicName = null;
            } else {
              _tmpClinicName = _cursor.getString(_cursorIndexOfClinicName);
            }
            final String _tmpCity;
            if (_cursor.isNull(_cursorIndexOfCity)) {
              _tmpCity = null;
            } else {
              _tmpCity = _cursor.getString(_cursorIndexOfCity);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final int _tmpConsultationFee;
            _tmpConsultationFee = _cursor.getInt(_cursorIndexOfConsultationFee);
            final boolean _tmpAvailableOnline;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAvailableOnline);
            _tmpAvailableOnline = _tmp_1 != 0;
            final String _tmpLanguages;
            if (_cursor.isNull(_cursorIndexOfLanguages)) {
              _tmpLanguages = null;
            } else {
              _tmpLanguages = _cursor.getString(_cursorIndexOfLanguages);
            }
            final boolean _tmpIsFavorite;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_2 != 0;
            _item = new DoctorEntity(_tmpId,_tmpName,_tmpSpecialty,_tmpClinicName,_tmpCity,_tmpPhone,_tmpIsVerified,_tmpRating,_tmpReviewCount,_tmpConsultationFee,_tmpAvailableOnline,_tmpLanguages,_tmpIsFavorite);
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
