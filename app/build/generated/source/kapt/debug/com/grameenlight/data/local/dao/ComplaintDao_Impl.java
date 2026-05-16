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
import com.grameenlight.data.local.entity.ComplaintEntity;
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
public final class ComplaintDao_Impl implements ComplaintDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ComplaintEntity> __insertionAdapterOfComplaintEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public ComplaintDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfComplaintEntity = new EntityInsertionAdapter<ComplaintEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `complaints` (`complaintId`,`poleId`,`reportedBy`,`status`,`resolutionStatus`,`reportedAt`,`villageName`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ComplaintEntity entity) {
        if (entity.getComplaintId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getComplaintId());
        }
        if (entity.getPoleId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getPoleId());
        }
        if (entity.getReportedBy() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getReportedBy());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getStatus());
        }
        if (entity.getResolutionStatus() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getResolutionStatus());
        }
        statement.bindLong(6, entity.getReportedAt());
        if (entity.getVillageName() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getVillageName());
        }
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM complaints";
        return _query;
      }
    };
  }

  @Override
  public Object insertComplaints(final List<ComplaintEntity> complaints,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfComplaintEntity.insert(complaints);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertComplaint(final ComplaintEntity complaint,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfComplaintEntity.insert(complaint);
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
  public Flow<List<ComplaintEntity>> getComplaintsByUser(final String uid) {
    final String _sql = "SELECT * FROM complaints WHERE reportedBy = ? ORDER BY reportedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (uid == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, uid);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"complaints"}, new Callable<List<ComplaintEntity>>() {
      @Override
      @NonNull
      public List<ComplaintEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfComplaintId = CursorUtil.getColumnIndexOrThrow(_cursor, "complaintId");
          final int _cursorIndexOfPoleId = CursorUtil.getColumnIndexOrThrow(_cursor, "poleId");
          final int _cursorIndexOfReportedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "reportedBy");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfResolutionStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "resolutionStatus");
          final int _cursorIndexOfReportedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reportedAt");
          final int _cursorIndexOfVillageName = CursorUtil.getColumnIndexOrThrow(_cursor, "villageName");
          final List<ComplaintEntity> _result = new ArrayList<ComplaintEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ComplaintEntity _item;
            final String _tmpComplaintId;
            if (_cursor.isNull(_cursorIndexOfComplaintId)) {
              _tmpComplaintId = null;
            } else {
              _tmpComplaintId = _cursor.getString(_cursorIndexOfComplaintId);
            }
            final String _tmpPoleId;
            if (_cursor.isNull(_cursorIndexOfPoleId)) {
              _tmpPoleId = null;
            } else {
              _tmpPoleId = _cursor.getString(_cursorIndexOfPoleId);
            }
            final String _tmpReportedBy;
            if (_cursor.isNull(_cursorIndexOfReportedBy)) {
              _tmpReportedBy = null;
            } else {
              _tmpReportedBy = _cursor.getString(_cursorIndexOfReportedBy);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpResolutionStatus;
            if (_cursor.isNull(_cursorIndexOfResolutionStatus)) {
              _tmpResolutionStatus = null;
            } else {
              _tmpResolutionStatus = _cursor.getString(_cursorIndexOfResolutionStatus);
            }
            final long _tmpReportedAt;
            _tmpReportedAt = _cursor.getLong(_cursorIndexOfReportedAt);
            final String _tmpVillageName;
            if (_cursor.isNull(_cursorIndexOfVillageName)) {
              _tmpVillageName = null;
            } else {
              _tmpVillageName = _cursor.getString(_cursorIndexOfVillageName);
            }
            _item = new ComplaintEntity(_tmpComplaintId,_tmpPoleId,_tmpReportedBy,_tmpStatus,_tmpResolutionStatus,_tmpReportedAt,_tmpVillageName);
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
  public Flow<List<ComplaintEntity>> getAllComplaints() {
    final String _sql = "SELECT * FROM complaints ORDER BY reportedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"complaints"}, new Callable<List<ComplaintEntity>>() {
      @Override
      @NonNull
      public List<ComplaintEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfComplaintId = CursorUtil.getColumnIndexOrThrow(_cursor, "complaintId");
          final int _cursorIndexOfPoleId = CursorUtil.getColumnIndexOrThrow(_cursor, "poleId");
          final int _cursorIndexOfReportedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "reportedBy");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfResolutionStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "resolutionStatus");
          final int _cursorIndexOfReportedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reportedAt");
          final int _cursorIndexOfVillageName = CursorUtil.getColumnIndexOrThrow(_cursor, "villageName");
          final List<ComplaintEntity> _result = new ArrayList<ComplaintEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ComplaintEntity _item;
            final String _tmpComplaintId;
            if (_cursor.isNull(_cursorIndexOfComplaintId)) {
              _tmpComplaintId = null;
            } else {
              _tmpComplaintId = _cursor.getString(_cursorIndexOfComplaintId);
            }
            final String _tmpPoleId;
            if (_cursor.isNull(_cursorIndexOfPoleId)) {
              _tmpPoleId = null;
            } else {
              _tmpPoleId = _cursor.getString(_cursorIndexOfPoleId);
            }
            final String _tmpReportedBy;
            if (_cursor.isNull(_cursorIndexOfReportedBy)) {
              _tmpReportedBy = null;
            } else {
              _tmpReportedBy = _cursor.getString(_cursorIndexOfReportedBy);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpResolutionStatus;
            if (_cursor.isNull(_cursorIndexOfResolutionStatus)) {
              _tmpResolutionStatus = null;
            } else {
              _tmpResolutionStatus = _cursor.getString(_cursorIndexOfResolutionStatus);
            }
            final long _tmpReportedAt;
            _tmpReportedAt = _cursor.getLong(_cursorIndexOfReportedAt);
            final String _tmpVillageName;
            if (_cursor.isNull(_cursorIndexOfVillageName)) {
              _tmpVillageName = null;
            } else {
              _tmpVillageName = _cursor.getString(_cursorIndexOfVillageName);
            }
            _item = new ComplaintEntity(_tmpComplaintId,_tmpPoleId,_tmpReportedBy,_tmpStatus,_tmpResolutionStatus,_tmpReportedAt,_tmpVillageName);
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
