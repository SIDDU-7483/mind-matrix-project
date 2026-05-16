package com.grameenlight.data.local.dao;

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
import com.grameenlight.data.local.entity.PoleEntity;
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
public final class PoleDao_Impl implements PoleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PoleEntity> __insertionAdapterOfPoleEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public PoleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPoleEntity = new EntityInsertionAdapter<PoleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `poles` (`poleId`,`latitude`,`longitude`,`currentStatus`,`lastUpdated`,`villageName`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PoleEntity entity) {
        if (entity.getPoleId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getPoleId());
        }
        statement.bindDouble(2, entity.getLatitude());
        statement.bindDouble(3, entity.getLongitude());
        if (entity.getCurrentStatus() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCurrentStatus());
        }
        statement.bindLong(5, entity.getLastUpdated());
        if (entity.getVillageName() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getVillageName());
        }
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM poles";
        return _query;
      }
    };
  }

  @Override
  public Object insertPoles(final List<PoleEntity> poles,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPoleEntity.insert(poles);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertPole(final PoleEntity pole, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPoleEntity.insert(pole);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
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
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PoleEntity>> getPolesByVillage(final String villageName) {
    final String _sql = "SELECT * FROM poles WHERE villageName = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (villageName == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, villageName);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"poles"}, new Callable<List<PoleEntity>>() {
      @Override
      @NonNull
      public List<PoleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPoleId = CursorUtil.getColumnIndexOrThrow(_cursor, "poleId");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfCurrentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "currentStatus");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final int _cursorIndexOfVillageName = CursorUtil.getColumnIndexOrThrow(_cursor, "villageName");
          final List<PoleEntity> _result = new ArrayList<PoleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PoleEntity _item;
            final String _tmpPoleId;
            if (_cursor.isNull(_cursorIndexOfPoleId)) {
              _tmpPoleId = null;
            } else {
              _tmpPoleId = _cursor.getString(_cursorIndexOfPoleId);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final String _tmpCurrentStatus;
            if (_cursor.isNull(_cursorIndexOfCurrentStatus)) {
              _tmpCurrentStatus = null;
            } else {
              _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
            }
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            final String _tmpVillageName;
            if (_cursor.isNull(_cursorIndexOfVillageName)) {
              _tmpVillageName = null;
            } else {
              _tmpVillageName = _cursor.getString(_cursorIndexOfVillageName);
            }
            _item = new PoleEntity(_tmpPoleId,_tmpLatitude,_tmpLongitude,_tmpCurrentStatus,_tmpLastUpdated,_tmpVillageName);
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
  public Flow<List<PoleEntity>> getAllPoles() {
    final String _sql = "SELECT * FROM poles";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"poles"}, new Callable<List<PoleEntity>>() {
      @Override
      @NonNull
      public List<PoleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPoleId = CursorUtil.getColumnIndexOrThrow(_cursor, "poleId");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfCurrentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "currentStatus");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final int _cursorIndexOfVillageName = CursorUtil.getColumnIndexOrThrow(_cursor, "villageName");
          final List<PoleEntity> _result = new ArrayList<PoleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PoleEntity _item;
            final String _tmpPoleId;
            if (_cursor.isNull(_cursorIndexOfPoleId)) {
              _tmpPoleId = null;
            } else {
              _tmpPoleId = _cursor.getString(_cursorIndexOfPoleId);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final String _tmpCurrentStatus;
            if (_cursor.isNull(_cursorIndexOfCurrentStatus)) {
              _tmpCurrentStatus = null;
            } else {
              _tmpCurrentStatus = _cursor.getString(_cursorIndexOfCurrentStatus);
            }
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            final String _tmpVillageName;
            if (_cursor.isNull(_cursorIndexOfVillageName)) {
              _tmpVillageName = null;
            } else {
              _tmpVillageName = _cursor.getString(_cursorIndexOfVillageName);
            }
            _item = new PoleEntity(_tmpPoleId,_tmpLatitude,_tmpLongitude,_tmpCurrentStatus,_tmpLastUpdated,_tmpVillageName);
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
