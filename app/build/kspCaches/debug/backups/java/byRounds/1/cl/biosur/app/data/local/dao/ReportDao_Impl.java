package cl.biosur.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import cl.biosur.app.data.local.entity.EquipmentEntity;
import cl.biosur.app.data.local.entity.MaterialEntity;
import cl.biosur.app.data.local.entity.MediaEntity;
import cl.biosur.app.data.local.entity.PersonnelEntity;
import cl.biosur.app.data.local.entity.ReportEntity;
import cl.biosur.app.data.local.relation.ReportWithDetails;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class ReportDao_Impl implements ReportDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ReportEntity> __insertionAdapterOfReportEntity;

  private final EntityDeletionOrUpdateAdapter<ReportEntity> __updateAdapterOfReportEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfMarkSynced;

  public ReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReportEntity = new EntityInsertionAdapter<ReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `reports` (`id`,`supervisorId`,`date`,`startTime`,`endTime`,`comments`,`latitude`,`longitude`,`address`,`status`,`synced`,`createdAt`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReportEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getSupervisorId());
        statement.bindLong(3, entity.getDate());
        statement.bindLong(4, entity.getStartTime());
        statement.bindLong(5, entity.getEndTime());
        statement.bindString(6, entity.getComments());
        if (entity.getLatitude() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getLongitude());
        }
        if (entity.getAddress() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAddress());
        }
        statement.bindString(10, entity.getStatus());
        final int _tmp = entity.getSynced() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getUpdatedAt());
      }
    };
    this.__updateAdapterOfReportEntity = new EntityDeletionOrUpdateAdapter<ReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `reports` SET `id` = ?,`supervisorId` = ?,`date` = ?,`startTime` = ?,`endTime` = ?,`comments` = ?,`latitude` = ?,`longitude` = ?,`address` = ?,`status` = ?,`synced` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReportEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getSupervisorId());
        statement.bindLong(3, entity.getDate());
        statement.bindLong(4, entity.getStartTime());
        statement.bindLong(5, entity.getEndTime());
        statement.bindString(6, entity.getComments());
        if (entity.getLatitude() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getLongitude());
        }
        if (entity.getAddress() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAddress());
        }
        statement.bindString(10, entity.getStatus());
        final int _tmp = entity.getSynced() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getUpdatedAt());
        statement.bindLong(14, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reports WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarkSynced = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET synced = 1, updatedAt = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final ReportEntity report, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfReportEntity.insertAndReturnId(report);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final ReportEntity report, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfReportEntity.handle(report);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final long reportId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, reportId);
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
  public Object markSynced(final long reportId, final long now,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkSynced.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, now);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, reportId);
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
          __preparedStmtOfMarkSynced.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object findById(final long id, final Continuation<? super ReportEntity> $completion) {
    final String _sql = "SELECT * FROM reports WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ReportEntity>() {
      @Override
      @Nullable
      public ReportEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSupervisorId = CursorUtil.getColumnIndexOrThrow(_cursor, "supervisorId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfComments = CursorUtil.getColumnIndexOrThrow(_cursor, "comments");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final ReportEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpSupervisorId;
            _tmpSupervisorId = _cursor.getLong(_cursorIndexOfSupervisorId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final long _tmpEndTime;
            _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSynced);
            _tmpSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new ReportEntity(_tmpId,_tmpSupervisorId,_tmpDate,_tmpStartTime,_tmpEndTime,_tmpComments,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpSynced,_tmpCreatedAt,_tmpUpdatedAt);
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
  public Flow<List<ReportEntity>> observeAll() {
    final String _sql = "SELECT * FROM reports ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSupervisorId = CursorUtil.getColumnIndexOrThrow(_cursor, "supervisorId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfComments = CursorUtil.getColumnIndexOrThrow(_cursor, "comments");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpSupervisorId;
            _tmpSupervisorId = _cursor.getLong(_cursorIndexOfSupervisorId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final long _tmpEndTime;
            _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSynced);
            _tmpSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new ReportEntity(_tmpId,_tmpSupervisorId,_tmpDate,_tmpStartTime,_tmpEndTime,_tmpComments,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpSynced,_tmpCreatedAt,_tmpUpdatedAt);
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
  public Flow<List<ReportEntity>> observeBySupervisor(final long supervisorId) {
    final String _sql = "SELECT * FROM reports WHERE supervisorId = ? ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, supervisorId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSupervisorId = CursorUtil.getColumnIndexOrThrow(_cursor, "supervisorId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfComments = CursorUtil.getColumnIndexOrThrow(_cursor, "comments");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpSupervisorId;
            _tmpSupervisorId = _cursor.getLong(_cursorIndexOfSupervisorId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final long _tmpEndTime;
            _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            final String _tmpComments;
            _tmpComments = _cursor.getString(_cursorIndexOfComments);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSynced);
            _tmpSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new ReportEntity(_tmpId,_tmpSupervisorId,_tmpDate,_tmpStartTime,_tmpEndTime,_tmpComments,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpSynced,_tmpCreatedAt,_tmpUpdatedAt);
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
  public Flow<Integer> observeCount() {
    final String _sql = "SELECT COUNT(*) FROM reports";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
  public Flow<Integer> observePendingSyncCount() {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE synced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
  public Object getWithDetails(final long id,
      final Continuation<? super ReportWithDetails> $completion) {
    final String _sql = "SELECT * FROM reports WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, true, _cancellationSignal, new Callable<ReportWithDetails>() {
      @Override
      @Nullable
      public ReportWithDetails call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfSupervisorId = CursorUtil.getColumnIndexOrThrow(_cursor, "supervisorId");
            final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
            final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
            final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
            final int _cursorIndexOfComments = CursorUtil.getColumnIndexOrThrow(_cursor, "comments");
            final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
            final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final LongSparseArray<ArrayList<MaterialEntity>> _collectionMaterials = new LongSparseArray<ArrayList<MaterialEntity>>();
            final LongSparseArray<ArrayList<EquipmentEntity>> _collectionEquipment = new LongSparseArray<ArrayList<EquipmentEntity>>();
            final LongSparseArray<ArrayList<PersonnelEntity>> _collectionPersonnel = new LongSparseArray<ArrayList<PersonnelEntity>>();
            final LongSparseArray<ArrayList<MediaEntity>> _collectionMedia = new LongSparseArray<ArrayList<MediaEntity>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMaterials.containsKey(_tmpKey)) {
                _collectionMaterials.put(_tmpKey, new ArrayList<MaterialEntity>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionEquipment.containsKey(_tmpKey_1)) {
                _collectionEquipment.put(_tmpKey_1, new ArrayList<EquipmentEntity>());
              }
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionPersonnel.containsKey(_tmpKey_2)) {
                _collectionPersonnel.put(_tmpKey_2, new ArrayList<PersonnelEntity>());
              }
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMedia.containsKey(_tmpKey_3)) {
                _collectionMedia.put(_tmpKey_3, new ArrayList<MediaEntity>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipmaterialsAsclBiosurAppDataLocalEntityMaterialEntity(_collectionMaterials);
            __fetchRelationshipequipmentAsclBiosurAppDataLocalEntityEquipmentEntity(_collectionEquipment);
            __fetchRelationshippersonnelAsclBiosurAppDataLocalEntityPersonnelEntity(_collectionPersonnel);
            __fetchRelationshipmediaAsclBiosurAppDataLocalEntityMediaEntity(_collectionMedia);
            final ReportWithDetails _result;
            if (_cursor.moveToFirst()) {
              final ReportEntity _tmpReport;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpSupervisorId;
              _tmpSupervisorId = _cursor.getLong(_cursorIndexOfSupervisorId);
              final long _tmpDate;
              _tmpDate = _cursor.getLong(_cursorIndexOfDate);
              final long _tmpStartTime;
              _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
              final long _tmpEndTime;
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
              final String _tmpComments;
              _tmpComments = _cursor.getString(_cursorIndexOfComments);
              final Double _tmpLatitude;
              if (_cursor.isNull(_cursorIndexOfLatitude)) {
                _tmpLatitude = null;
              } else {
                _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
              }
              final Double _tmpLongitude;
              if (_cursor.isNull(_cursorIndexOfLongitude)) {
                _tmpLongitude = null;
              } else {
                _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              final boolean _tmpSynced;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfSynced);
              _tmpSynced = _tmp != 0;
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpReport = new ReportEntity(_tmpId,_tmpSupervisorId,_tmpDate,_tmpStartTime,_tmpEndTime,_tmpComments,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpSynced,_tmpCreatedAt,_tmpUpdatedAt);
              final ArrayList<MaterialEntity> _tmpMaterialsCollection;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfId);
              _tmpMaterialsCollection = _collectionMaterials.get(_tmpKey_4);
              final ArrayList<EquipmentEntity> _tmpEquipmentCollection;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfId);
              _tmpEquipmentCollection = _collectionEquipment.get(_tmpKey_5);
              final ArrayList<PersonnelEntity> _tmpPersonnelCollection;
              final long _tmpKey_6;
              _tmpKey_6 = _cursor.getLong(_cursorIndexOfId);
              _tmpPersonnelCollection = _collectionPersonnel.get(_tmpKey_6);
              final ArrayList<MediaEntity> _tmpMediaCollection;
              final long _tmpKey_7;
              _tmpKey_7 = _cursor.getLong(_cursorIndexOfId);
              _tmpMediaCollection = _collectionMedia.get(_tmpKey_7);
              _result = new ReportWithDetails(_tmpReport,_tmpMaterialsCollection,_tmpEquipmentCollection,_tmpPersonnelCollection,_tmpMediaCollection);
            } else {
              _result = null;
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
            _statement.release();
          }
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ReportWithDetails>> observeAllWithDetails() {
    final String _sql = "SELECT * FROM reports ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"materials", "equipment",
        "personnel", "media", "reports"}, new Callable<List<ReportWithDetails>>() {
      @Override
      @NonNull
      public List<ReportWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfSupervisorId = CursorUtil.getColumnIndexOrThrow(_cursor, "supervisorId");
            final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
            final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
            final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
            final int _cursorIndexOfComments = CursorUtil.getColumnIndexOrThrow(_cursor, "comments");
            final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
            final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final LongSparseArray<ArrayList<MaterialEntity>> _collectionMaterials = new LongSparseArray<ArrayList<MaterialEntity>>();
            final LongSparseArray<ArrayList<EquipmentEntity>> _collectionEquipment = new LongSparseArray<ArrayList<EquipmentEntity>>();
            final LongSparseArray<ArrayList<PersonnelEntity>> _collectionPersonnel = new LongSparseArray<ArrayList<PersonnelEntity>>();
            final LongSparseArray<ArrayList<MediaEntity>> _collectionMedia = new LongSparseArray<ArrayList<MediaEntity>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMaterials.containsKey(_tmpKey)) {
                _collectionMaterials.put(_tmpKey, new ArrayList<MaterialEntity>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionEquipment.containsKey(_tmpKey_1)) {
                _collectionEquipment.put(_tmpKey_1, new ArrayList<EquipmentEntity>());
              }
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionPersonnel.containsKey(_tmpKey_2)) {
                _collectionPersonnel.put(_tmpKey_2, new ArrayList<PersonnelEntity>());
              }
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMedia.containsKey(_tmpKey_3)) {
                _collectionMedia.put(_tmpKey_3, new ArrayList<MediaEntity>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipmaterialsAsclBiosurAppDataLocalEntityMaterialEntity(_collectionMaterials);
            __fetchRelationshipequipmentAsclBiosurAppDataLocalEntityEquipmentEntity(_collectionEquipment);
            __fetchRelationshippersonnelAsclBiosurAppDataLocalEntityPersonnelEntity(_collectionPersonnel);
            __fetchRelationshipmediaAsclBiosurAppDataLocalEntityMediaEntity(_collectionMedia);
            final List<ReportWithDetails> _result = new ArrayList<ReportWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final ReportWithDetails _item;
              final ReportEntity _tmpReport;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpSupervisorId;
              _tmpSupervisorId = _cursor.getLong(_cursorIndexOfSupervisorId);
              final long _tmpDate;
              _tmpDate = _cursor.getLong(_cursorIndexOfDate);
              final long _tmpStartTime;
              _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
              final long _tmpEndTime;
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
              final String _tmpComments;
              _tmpComments = _cursor.getString(_cursorIndexOfComments);
              final Double _tmpLatitude;
              if (_cursor.isNull(_cursorIndexOfLatitude)) {
                _tmpLatitude = null;
              } else {
                _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
              }
              final Double _tmpLongitude;
              if (_cursor.isNull(_cursorIndexOfLongitude)) {
                _tmpLongitude = null;
              } else {
                _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              final boolean _tmpSynced;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfSynced);
              _tmpSynced = _tmp != 0;
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpReport = new ReportEntity(_tmpId,_tmpSupervisorId,_tmpDate,_tmpStartTime,_tmpEndTime,_tmpComments,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpSynced,_tmpCreatedAt,_tmpUpdatedAt);
              final ArrayList<MaterialEntity> _tmpMaterialsCollection;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfId);
              _tmpMaterialsCollection = _collectionMaterials.get(_tmpKey_4);
              final ArrayList<EquipmentEntity> _tmpEquipmentCollection;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfId);
              _tmpEquipmentCollection = _collectionEquipment.get(_tmpKey_5);
              final ArrayList<PersonnelEntity> _tmpPersonnelCollection;
              final long _tmpKey_6;
              _tmpKey_6 = _cursor.getLong(_cursorIndexOfId);
              _tmpPersonnelCollection = _collectionPersonnel.get(_tmpKey_6);
              final ArrayList<MediaEntity> _tmpMediaCollection;
              final long _tmpKey_7;
              _tmpKey_7 = _cursor.getLong(_cursorIndexOfId);
              _tmpMediaCollection = _collectionMedia.get(_tmpKey_7);
              _item = new ReportWithDetails(_tmpReport,_tmpMaterialsCollection,_tmpEquipmentCollection,_tmpPersonnelCollection,_tmpMediaCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ReportWithDetails>> observeBySupervisorWithDetails(final long supervisorId) {
    final String _sql = "SELECT * FROM reports WHERE supervisorId = ? ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, supervisorId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"materials", "equipment",
        "personnel", "media", "reports"}, new Callable<List<ReportWithDetails>>() {
      @Override
      @NonNull
      public List<ReportWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfSupervisorId = CursorUtil.getColumnIndexOrThrow(_cursor, "supervisorId");
            final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
            final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
            final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
            final int _cursorIndexOfComments = CursorUtil.getColumnIndexOrThrow(_cursor, "comments");
            final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
            final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final LongSparseArray<ArrayList<MaterialEntity>> _collectionMaterials = new LongSparseArray<ArrayList<MaterialEntity>>();
            final LongSparseArray<ArrayList<EquipmentEntity>> _collectionEquipment = new LongSparseArray<ArrayList<EquipmentEntity>>();
            final LongSparseArray<ArrayList<PersonnelEntity>> _collectionPersonnel = new LongSparseArray<ArrayList<PersonnelEntity>>();
            final LongSparseArray<ArrayList<MediaEntity>> _collectionMedia = new LongSparseArray<ArrayList<MediaEntity>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMaterials.containsKey(_tmpKey)) {
                _collectionMaterials.put(_tmpKey, new ArrayList<MaterialEntity>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionEquipment.containsKey(_tmpKey_1)) {
                _collectionEquipment.put(_tmpKey_1, new ArrayList<EquipmentEntity>());
              }
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionPersonnel.containsKey(_tmpKey_2)) {
                _collectionPersonnel.put(_tmpKey_2, new ArrayList<PersonnelEntity>());
              }
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMedia.containsKey(_tmpKey_3)) {
                _collectionMedia.put(_tmpKey_3, new ArrayList<MediaEntity>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipmaterialsAsclBiosurAppDataLocalEntityMaterialEntity(_collectionMaterials);
            __fetchRelationshipequipmentAsclBiosurAppDataLocalEntityEquipmentEntity(_collectionEquipment);
            __fetchRelationshippersonnelAsclBiosurAppDataLocalEntityPersonnelEntity(_collectionPersonnel);
            __fetchRelationshipmediaAsclBiosurAppDataLocalEntityMediaEntity(_collectionMedia);
            final List<ReportWithDetails> _result = new ArrayList<ReportWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final ReportWithDetails _item;
              final ReportEntity _tmpReport;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpSupervisorId;
              _tmpSupervisorId = _cursor.getLong(_cursorIndexOfSupervisorId);
              final long _tmpDate;
              _tmpDate = _cursor.getLong(_cursorIndexOfDate);
              final long _tmpStartTime;
              _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
              final long _tmpEndTime;
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
              final String _tmpComments;
              _tmpComments = _cursor.getString(_cursorIndexOfComments);
              final Double _tmpLatitude;
              if (_cursor.isNull(_cursorIndexOfLatitude)) {
                _tmpLatitude = null;
              } else {
                _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
              }
              final Double _tmpLongitude;
              if (_cursor.isNull(_cursorIndexOfLongitude)) {
                _tmpLongitude = null;
              } else {
                _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              final boolean _tmpSynced;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfSynced);
              _tmpSynced = _tmp != 0;
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpReport = new ReportEntity(_tmpId,_tmpSupervisorId,_tmpDate,_tmpStartTime,_tmpEndTime,_tmpComments,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpSynced,_tmpCreatedAt,_tmpUpdatedAt);
              final ArrayList<MaterialEntity> _tmpMaterialsCollection;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfId);
              _tmpMaterialsCollection = _collectionMaterials.get(_tmpKey_4);
              final ArrayList<EquipmentEntity> _tmpEquipmentCollection;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfId);
              _tmpEquipmentCollection = _collectionEquipment.get(_tmpKey_5);
              final ArrayList<PersonnelEntity> _tmpPersonnelCollection;
              final long _tmpKey_6;
              _tmpKey_6 = _cursor.getLong(_cursorIndexOfId);
              _tmpPersonnelCollection = _collectionPersonnel.get(_tmpKey_6);
              final ArrayList<MediaEntity> _tmpMediaCollection;
              final long _tmpKey_7;
              _tmpKey_7 = _cursor.getLong(_cursorIndexOfId);
              _tmpMediaCollection = _collectionMedia.get(_tmpKey_7);
              _item = new ReportWithDetails(_tmpReport,_tmpMaterialsCollection,_tmpEquipmentCollection,_tmpPersonnelCollection,_tmpMediaCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ReportWithDetails>> observePendingSyncWithDetails() {
    final String _sql = "SELECT * FROM reports WHERE synced = 0 ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"materials", "equipment",
        "personnel", "media", "reports"}, new Callable<List<ReportWithDetails>>() {
      @Override
      @NonNull
      public List<ReportWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfSupervisorId = CursorUtil.getColumnIndexOrThrow(_cursor, "supervisorId");
            final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
            final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
            final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
            final int _cursorIndexOfComments = CursorUtil.getColumnIndexOrThrow(_cursor, "comments");
            final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
            final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
            final LongSparseArray<ArrayList<MaterialEntity>> _collectionMaterials = new LongSparseArray<ArrayList<MaterialEntity>>();
            final LongSparseArray<ArrayList<EquipmentEntity>> _collectionEquipment = new LongSparseArray<ArrayList<EquipmentEntity>>();
            final LongSparseArray<ArrayList<PersonnelEntity>> _collectionPersonnel = new LongSparseArray<ArrayList<PersonnelEntity>>();
            final LongSparseArray<ArrayList<MediaEntity>> _collectionMedia = new LongSparseArray<ArrayList<MediaEntity>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMaterials.containsKey(_tmpKey)) {
                _collectionMaterials.put(_tmpKey, new ArrayList<MaterialEntity>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionEquipment.containsKey(_tmpKey_1)) {
                _collectionEquipment.put(_tmpKey_1, new ArrayList<EquipmentEntity>());
              }
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionPersonnel.containsKey(_tmpKey_2)) {
                _collectionPersonnel.put(_tmpKey_2, new ArrayList<PersonnelEntity>());
              }
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionMedia.containsKey(_tmpKey_3)) {
                _collectionMedia.put(_tmpKey_3, new ArrayList<MediaEntity>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipmaterialsAsclBiosurAppDataLocalEntityMaterialEntity(_collectionMaterials);
            __fetchRelationshipequipmentAsclBiosurAppDataLocalEntityEquipmentEntity(_collectionEquipment);
            __fetchRelationshippersonnelAsclBiosurAppDataLocalEntityPersonnelEntity(_collectionPersonnel);
            __fetchRelationshipmediaAsclBiosurAppDataLocalEntityMediaEntity(_collectionMedia);
            final List<ReportWithDetails> _result = new ArrayList<ReportWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final ReportWithDetails _item;
              final ReportEntity _tmpReport;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpSupervisorId;
              _tmpSupervisorId = _cursor.getLong(_cursorIndexOfSupervisorId);
              final long _tmpDate;
              _tmpDate = _cursor.getLong(_cursorIndexOfDate);
              final long _tmpStartTime;
              _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
              final long _tmpEndTime;
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
              final String _tmpComments;
              _tmpComments = _cursor.getString(_cursorIndexOfComments);
              final Double _tmpLatitude;
              if (_cursor.isNull(_cursorIndexOfLatitude)) {
                _tmpLatitude = null;
              } else {
                _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
              }
              final Double _tmpLongitude;
              if (_cursor.isNull(_cursorIndexOfLongitude)) {
                _tmpLongitude = null;
              } else {
                _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              final boolean _tmpSynced;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfSynced);
              _tmpSynced = _tmp != 0;
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpReport = new ReportEntity(_tmpId,_tmpSupervisorId,_tmpDate,_tmpStartTime,_tmpEndTime,_tmpComments,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpSynced,_tmpCreatedAt,_tmpUpdatedAt);
              final ArrayList<MaterialEntity> _tmpMaterialsCollection;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfId);
              _tmpMaterialsCollection = _collectionMaterials.get(_tmpKey_4);
              final ArrayList<EquipmentEntity> _tmpEquipmentCollection;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfId);
              _tmpEquipmentCollection = _collectionEquipment.get(_tmpKey_5);
              final ArrayList<PersonnelEntity> _tmpPersonnelCollection;
              final long _tmpKey_6;
              _tmpKey_6 = _cursor.getLong(_cursorIndexOfId);
              _tmpPersonnelCollection = _collectionPersonnel.get(_tmpKey_6);
              final ArrayList<MediaEntity> _tmpMediaCollection;
              final long _tmpKey_7;
              _tmpKey_7 = _cursor.getLong(_cursorIndexOfId);
              _tmpMediaCollection = _collectionMedia.get(_tmpKey_7);
              _item = new ReportWithDetails(_tmpReport,_tmpMaterialsCollection,_tmpEquipmentCollection,_tmpPersonnelCollection,_tmpMediaCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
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

  private void __fetchRelationshipmaterialsAsclBiosurAppDataLocalEntityMaterialEntity(
      @NonNull final LongSparseArray<ArrayList<MaterialEntity>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipmaterialsAsclBiosurAppDataLocalEntityMaterialEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`reportId`,`name`,`quantity`,`unit` FROM `materials` WHERE `reportId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "reportId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfReportId = 1;
      final int _cursorIndexOfName = 2;
      final int _cursorIndexOfQuantity = 3;
      final int _cursorIndexOfUnit = 4;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<MaterialEntity> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final MaterialEntity _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final long _tmpReportId;
          _tmpReportId = _cursor.getLong(_cursorIndexOfReportId);
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final double _tmpQuantity;
          _tmpQuantity = _cursor.getDouble(_cursorIndexOfQuantity);
          final String _tmpUnit;
          _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
          _item_1 = new MaterialEntity(_tmpId,_tmpReportId,_tmpName,_tmpQuantity,_tmpUnit);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }

  private void __fetchRelationshipequipmentAsclBiosurAppDataLocalEntityEquipmentEntity(
      @NonNull final LongSparseArray<ArrayList<EquipmentEntity>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipequipmentAsclBiosurAppDataLocalEntityEquipmentEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`reportId`,`name`,`quantity`,`notes` FROM `equipment` WHERE `reportId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "reportId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfReportId = 1;
      final int _cursorIndexOfName = 2;
      final int _cursorIndexOfQuantity = 3;
      final int _cursorIndexOfNotes = 4;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<EquipmentEntity> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final EquipmentEntity _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final long _tmpReportId;
          _tmpReportId = _cursor.getLong(_cursorIndexOfReportId);
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final int _tmpQuantity;
          _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
          final String _tmpNotes;
          if (_cursor.isNull(_cursorIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
          }
          _item_1 = new EquipmentEntity(_tmpId,_tmpReportId,_tmpName,_tmpQuantity,_tmpNotes);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }

  private void __fetchRelationshippersonnelAsclBiosurAppDataLocalEntityPersonnelEntity(
      @NonNull final LongSparseArray<ArrayList<PersonnelEntity>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshippersonnelAsclBiosurAppDataLocalEntityPersonnelEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`reportId`,`employeeId`,`name`,`functionInWork` FROM `personnel` WHERE `reportId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "reportId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfReportId = 1;
      final int _cursorIndexOfEmployeeId = 2;
      final int _cursorIndexOfName = 3;
      final int _cursorIndexOfFunctionInWork = 4;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<PersonnelEntity> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final PersonnelEntity _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final long _tmpReportId;
          _tmpReportId = _cursor.getLong(_cursorIndexOfReportId);
          final Long _tmpEmployeeId;
          if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
            _tmpEmployeeId = null;
          } else {
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
          }
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final String _tmpFunctionInWork;
          _tmpFunctionInWork = _cursor.getString(_cursorIndexOfFunctionInWork);
          _item_1 = new PersonnelEntity(_tmpId,_tmpReportId,_tmpEmployeeId,_tmpName,_tmpFunctionInWork);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }

  private void __fetchRelationshipmediaAsclBiosurAppDataLocalEntityMediaEntity(
      @NonNull final LongSparseArray<ArrayList<MediaEntity>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipmediaAsclBiosurAppDataLocalEntityMediaEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`reportId`,`type`,`filePath`,`thumbnailPath`,`comment`,`capturedAt` FROM `media` WHERE `reportId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "reportId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfReportId = 1;
      final int _cursorIndexOfType = 2;
      final int _cursorIndexOfFilePath = 3;
      final int _cursorIndexOfThumbnailPath = 4;
      final int _cursorIndexOfComment = 5;
      final int _cursorIndexOfCapturedAt = 6;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<MediaEntity> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final MediaEntity _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final long _tmpReportId;
          _tmpReportId = _cursor.getLong(_cursorIndexOfReportId);
          final String _tmpType;
          _tmpType = _cursor.getString(_cursorIndexOfType);
          final String _tmpFilePath;
          _tmpFilePath = _cursor.getString(_cursorIndexOfFilePath);
          final String _tmpThumbnailPath;
          if (_cursor.isNull(_cursorIndexOfThumbnailPath)) {
            _tmpThumbnailPath = null;
          } else {
            _tmpThumbnailPath = _cursor.getString(_cursorIndexOfThumbnailPath);
          }
          final String _tmpComment;
          if (_cursor.isNull(_cursorIndexOfComment)) {
            _tmpComment = null;
          } else {
            _tmpComment = _cursor.getString(_cursorIndexOfComment);
          }
          final long _tmpCapturedAt;
          _tmpCapturedAt = _cursor.getLong(_cursorIndexOfCapturedAt);
          _item_1 = new MediaEntity(_tmpId,_tmpReportId,_tmpType,_tmpFilePath,_tmpThumbnailPath,_tmpComment,_tmpCapturedAt);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
