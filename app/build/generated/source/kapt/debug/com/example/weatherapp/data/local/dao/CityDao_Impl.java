package com.example.weatherapp.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.example.weatherapp.data.local.entity.CityEntity;
import java.lang.Class;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class CityDao_Impl implements CityDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<CityEntity> __insertAdapterOfCityEntity;

  private final EntityDeleteOrUpdateAdapter<CityEntity> __deleteAdapterOfCityEntity;

  private final EntityDeleteOrUpdateAdapter<CityEntity> __updateAdapterOfCityEntity;

  public CityDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfCityEntity = new EntityInsertAdapter<CityEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `cities` (`id`,`name`,`country`,`adminArea`,`latitude`,`longitude`,`isCurrent`,`addedAt`,`orderIndex`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final CityEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getCountry() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getCountry());
        }
        if (entity.getAdminArea() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getAdminArea());
        }
        statement.bindDouble(5, entity.getLatitude());
        statement.bindDouble(6, entity.getLongitude());
        final int _tmp = entity.isCurrent() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getAddedAt());
        statement.bindLong(9, entity.getOrderIndex());
      }
    };
    this.__deleteAdapterOfCityEntity = new EntityDeleteOrUpdateAdapter<CityEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `cities` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final CityEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfCityEntity = new EntityDeleteOrUpdateAdapter<CityEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `cities` SET `id` = ?,`name` = ?,`country` = ?,`adminArea` = ?,`latitude` = ?,`longitude` = ?,`isCurrent` = ?,`addedAt` = ?,`orderIndex` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final CityEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getCountry() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getCountry());
        }
        if (entity.getAdminArea() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getAdminArea());
        }
        statement.bindDouble(5, entity.getLatitude());
        statement.bindDouble(6, entity.getLongitude());
        final int _tmp = entity.isCurrent() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getAddedAt());
        statement.bindLong(9, entity.getOrderIndex());
        if (entity.getId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getId());
        }
      }
    };
  }

  @Override
  public Object insertCity(final CityEntity city, final Continuation<? super Unit> $completion) {
    if (city == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfCityEntity.insert(_connection, city);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertCities(final List<CityEntity> cities,
      final Continuation<? super Unit> $completion) {
    if (cities == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfCityEntity.insert(_connection, cities);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object deleteCity(final CityEntity city, final Continuation<? super Unit> $completion) {
    if (city == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfCityEntity.handle(_connection, city);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateCity(final CityEntity city, final Continuation<? super Unit> $completion) {
    if (city == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfCityEntity.handle(_connection, city);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<CityEntity>> getAllCities() {
    final String _sql = "SELECT * FROM cities ORDER BY orderIndex ASC, addedAt DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"cities"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfCountry = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "country");
        final int _columnIndexOfAdminArea = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "adminArea");
        final int _columnIndexOfLatitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "latitude");
        final int _columnIndexOfLongitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "longitude");
        final int _columnIndexOfIsCurrent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCurrent");
        final int _columnIndexOfAddedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "addedAt");
        final int _columnIndexOfOrderIndex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "orderIndex");
        final List<CityEntity> _result = new ArrayList<CityEntity>();
        while (_stmt.step()) {
          final CityEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpCountry;
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null;
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry);
          }
          final String _tmpAdminArea;
          if (_stmt.isNull(_columnIndexOfAdminArea)) {
            _tmpAdminArea = null;
          } else {
            _tmpAdminArea = _stmt.getText(_columnIndexOfAdminArea);
          }
          final double _tmpLatitude;
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude);
          final double _tmpLongitude;
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude);
          final boolean _tmpIsCurrent;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCurrent));
          _tmpIsCurrent = _tmp != 0;
          final long _tmpAddedAt;
          _tmpAddedAt = _stmt.getLong(_columnIndexOfAddedAt);
          final int _tmpOrderIndex;
          _tmpOrderIndex = (int) (_stmt.getLong(_columnIndexOfOrderIndex));
          _item = new CityEntity(_tmpId,_tmpName,_tmpCountry,_tmpAdminArea,_tmpLatitude,_tmpLongitude,_tmpIsCurrent,_tmpAddedAt,_tmpOrderIndex);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getCityById(final String cityId,
      final Continuation<? super CityEntity> $completion) {
    final String _sql = "SELECT * FROM cities WHERE id = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (cityId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, cityId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfCountry = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "country");
        final int _columnIndexOfAdminArea = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "adminArea");
        final int _columnIndexOfLatitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "latitude");
        final int _columnIndexOfLongitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "longitude");
        final int _columnIndexOfIsCurrent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCurrent");
        final int _columnIndexOfAddedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "addedAt");
        final int _columnIndexOfOrderIndex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "orderIndex");
        final CityEntity _result;
        if (_stmt.step()) {
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpCountry;
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null;
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry);
          }
          final String _tmpAdminArea;
          if (_stmt.isNull(_columnIndexOfAdminArea)) {
            _tmpAdminArea = null;
          } else {
            _tmpAdminArea = _stmt.getText(_columnIndexOfAdminArea);
          }
          final double _tmpLatitude;
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude);
          final double _tmpLongitude;
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude);
          final boolean _tmpIsCurrent;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCurrent));
          _tmpIsCurrent = _tmp != 0;
          final long _tmpAddedAt;
          _tmpAddedAt = _stmt.getLong(_columnIndexOfAddedAt);
          final int _tmpOrderIndex;
          _tmpOrderIndex = (int) (_stmt.getLong(_columnIndexOfOrderIndex));
          _result = new CityEntity(_tmpId,_tmpName,_tmpCountry,_tmpAdminArea,_tmpLatitude,_tmpLongitude,_tmpIsCurrent,_tmpAddedAt,_tmpOrderIndex);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getCurrentCity(final Continuation<? super CityEntity> $completion) {
    final String _sql = "SELECT * FROM cities WHERE isCurrent = 1 LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfCountry = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "country");
        final int _columnIndexOfAdminArea = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "adminArea");
        final int _columnIndexOfLatitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "latitude");
        final int _columnIndexOfLongitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "longitude");
        final int _columnIndexOfIsCurrent = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCurrent");
        final int _columnIndexOfAddedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "addedAt");
        final int _columnIndexOfOrderIndex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "orderIndex");
        final CityEntity _result;
        if (_stmt.step()) {
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpCountry;
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null;
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry);
          }
          final String _tmpAdminArea;
          if (_stmt.isNull(_columnIndexOfAdminArea)) {
            _tmpAdminArea = null;
          } else {
            _tmpAdminArea = _stmt.getText(_columnIndexOfAdminArea);
          }
          final double _tmpLatitude;
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude);
          final double _tmpLongitude;
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude);
          final boolean _tmpIsCurrent;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCurrent));
          _tmpIsCurrent = _tmp != 0;
          final long _tmpAddedAt;
          _tmpAddedAt = _stmt.getLong(_columnIndexOfAddedAt);
          final int _tmpOrderIndex;
          _tmpOrderIndex = (int) (_stmt.getLong(_columnIndexOfOrderIndex));
          _result = new CityEntity(_tmpId,_tmpName,_tmpCountry,_tmpAdminArea,_tmpLatitude,_tmpLongitude,_tmpIsCurrent,_tmpAddedAt,_tmpOrderIndex);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getCityCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM cities";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteCityById(final String cityId, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM cities WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (cityId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, cityId);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object clearCurrentCity(final Continuation<? super Unit> $completion) {
    final String _sql = "UPDATE cities SET isCurrent = 0 WHERE isCurrent = 1";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object setCurrentCity(final String cityId, final Continuation<? super Unit> $completion) {
    final String _sql = "UPDATE cities SET isCurrent = 1 WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (cityId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, cityId);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
