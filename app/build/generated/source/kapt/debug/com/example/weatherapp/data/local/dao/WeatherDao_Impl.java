package com.example.weatherapp.data.local.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.example.weatherapp.data.local.entity.CurrentWeatherEntity;
import com.example.weatherapp.data.local.entity.ForecastEntity;
import java.lang.Boolean;
import java.lang.Class;
import java.lang.Double;
import java.lang.Integer;
import java.lang.Long;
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
public final class WeatherDao_Impl implements WeatherDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<CurrentWeatherEntity> __insertAdapterOfCurrentWeatherEntity;

  private final EntityInsertAdapter<ForecastEntity> __insertAdapterOfForecastEntity;

  public WeatherDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfCurrentWeatherEntity = new EntityInsertAdapter<CurrentWeatherEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `current_weather` (`cityId`,`temperature`,`feelsLike`,`humidity`,`windSpeed`,`windDirection`,`pressure`,`visibility`,`cloudCover`,`weatherCondition`,`iconCode`,`sunrise`,`sunset`,`moonrise`,`moonset`,`uvIndex`,`airQuality`,`precipitation1h`,`precipitation24h`,`timestamp`,`lastUpdated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final CurrentWeatherEntity entity) {
        if (entity.getCityId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getCityId());
        }
        statement.bindDouble(2, entity.getTemperature());
        statement.bindDouble(3, entity.getFeelsLike());
        statement.bindLong(4, entity.getHumidity());
        statement.bindDouble(5, entity.getWindSpeed());
        if (entity.getWindDirection() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getWindDirection());
        }
        statement.bindDouble(7, entity.getPressure());
        if (entity.getVisibility() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getVisibility());
        }
        if (entity.getCloudCover() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getCloudCover());
        }
        if (entity.getWeatherCondition() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getWeatherCondition());
        }
        if (entity.getIconCode() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getIconCode());
        }
        statement.bindLong(12, entity.getSunrise());
        statement.bindLong(13, entity.getSunset());
        if (entity.getMoonrise() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getMoonrise());
        }
        if (entity.getMoonset() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getMoonset());
        }
        if (entity.getUvIndex() == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, entity.getUvIndex());
        }
        if (entity.getAirQuality() == null) {
          statement.bindNull(17);
        } else {
          statement.bindLong(17, entity.getAirQuality());
        }
        if (entity.getPrecipitation1h() == null) {
          statement.bindNull(18);
        } else {
          statement.bindDouble(18, entity.getPrecipitation1h());
        }
        if (entity.getPrecipitation24h() == null) {
          statement.bindNull(19);
        } else {
          statement.bindDouble(19, entity.getPrecipitation24h());
        }
        statement.bindLong(20, entity.getTimestamp());
        statement.bindLong(21, entity.getLastUpdated());
      }
    };
    this.__insertAdapterOfForecastEntity = new EntityInsertAdapter<ForecastEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `forecast` (`id`,`cityId`,`date`,`highTemp`,`lowTemp`,`dayCondition`,`nightCondition`,`dayIcon`,`nightIcon`,`humidity`,`windSpeed`,`windDirection`,`precipitation`,`precipitationProb`,`sunrise`,`sunset`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ForecastEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCityId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getCityId());
        }
        if (entity.getDate() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getDate());
        }
        statement.bindDouble(4, entity.getHighTemp());
        statement.bindDouble(5, entity.getLowTemp());
        if (entity.getDayCondition() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getDayCondition());
        }
        if (entity.getNightCondition() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getNightCondition());
        }
        if (entity.getDayIcon() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getDayIcon());
        }
        if (entity.getNightIcon() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getNightIcon());
        }
        if (entity.getHumidity() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getHumidity());
        }
        if (entity.getWindSpeed() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getWindSpeed());
        }
        if (entity.getWindDirection() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getWindDirection());
        }
        if (entity.getPrecipitation() == null) {
          statement.bindNull(13);
        } else {
          statement.bindDouble(13, entity.getPrecipitation());
        }
        if (entity.getPrecipitationProb() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getPrecipitationProb());
        }
        if (entity.getSunrise() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getSunrise());
        }
        if (entity.getSunset() == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, entity.getSunset());
        }
        statement.bindLong(17, entity.getTimestamp());
      }
    };
  }

  @Override
  public Object insertCurrentWeather(final CurrentWeatherEntity weather,
      final Continuation<? super Unit> $completion) {
    if (weather == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfCurrentWeatherEntity.insert(_connection, weather);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertForecast(final ForecastEntity forecast,
      final Continuation<? super Unit> $completion) {
    if (forecast == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfForecastEntity.insert(_connection, forecast);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertForecasts(final List<ForecastEntity> forecasts,
      final Continuation<? super Unit> $completion) {
    if (forecasts == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfForecastEntity.insert(_connection, forecasts);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateWeatherData(final CurrentWeatherEntity currentWeather,
      final List<ForecastEntity> forecasts, final Continuation<? super Unit> $completion) {
    return DBUtil.performInTransactionSuspending(__db, (_cont) -> {
      return WeatherDao.DefaultImpls.updateWeatherData(WeatherDao_Impl.this, currentWeather, forecasts, _cont);
    }, $completion);
  }

  @Override
  public Object getCurrentWeather(final String cityId,
      final Continuation<? super CurrentWeatherEntity> $completion) {
    final String _sql = "SELECT * FROM current_weather WHERE cityId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (cityId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, cityId);
        }
        final int _columnIndexOfCityId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "cityId");
        final int _columnIndexOfTemperature = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "temperature");
        final int _columnIndexOfFeelsLike = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "feelsLike");
        final int _columnIndexOfHumidity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "humidity");
        final int _columnIndexOfWindSpeed = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "windSpeed");
        final int _columnIndexOfWindDirection = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "windDirection");
        final int _columnIndexOfPressure = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "pressure");
        final int _columnIndexOfVisibility = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "visibility");
        final int _columnIndexOfCloudCover = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "cloudCover");
        final int _columnIndexOfWeatherCondition = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "weatherCondition");
        final int _columnIndexOfIconCode = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "iconCode");
        final int _columnIndexOfSunrise = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sunrise");
        final int _columnIndexOfSunset = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sunset");
        final int _columnIndexOfMoonrise = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "moonrise");
        final int _columnIndexOfMoonset = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "moonset");
        final int _columnIndexOfUvIndex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "uvIndex");
        final int _columnIndexOfAirQuality = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "airQuality");
        final int _columnIndexOfPrecipitation1h = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "precipitation1h");
        final int _columnIndexOfPrecipitation24h = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "precipitation24h");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfLastUpdated = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lastUpdated");
        final CurrentWeatherEntity _result;
        if (_stmt.step()) {
          final String _tmpCityId;
          if (_stmt.isNull(_columnIndexOfCityId)) {
            _tmpCityId = null;
          } else {
            _tmpCityId = _stmt.getText(_columnIndexOfCityId);
          }
          final double _tmpTemperature;
          _tmpTemperature = _stmt.getDouble(_columnIndexOfTemperature);
          final double _tmpFeelsLike;
          _tmpFeelsLike = _stmt.getDouble(_columnIndexOfFeelsLike);
          final int _tmpHumidity;
          _tmpHumidity = (int) (_stmt.getLong(_columnIndexOfHumidity));
          final double _tmpWindSpeed;
          _tmpWindSpeed = _stmt.getDouble(_columnIndexOfWindSpeed);
          final Integer _tmpWindDirection;
          if (_stmt.isNull(_columnIndexOfWindDirection)) {
            _tmpWindDirection = null;
          } else {
            _tmpWindDirection = (int) (_stmt.getLong(_columnIndexOfWindDirection));
          }
          final double _tmpPressure;
          _tmpPressure = _stmt.getDouble(_columnIndexOfPressure);
          final Integer _tmpVisibility;
          if (_stmt.isNull(_columnIndexOfVisibility)) {
            _tmpVisibility = null;
          } else {
            _tmpVisibility = (int) (_stmt.getLong(_columnIndexOfVisibility));
          }
          final Integer _tmpCloudCover;
          if (_stmt.isNull(_columnIndexOfCloudCover)) {
            _tmpCloudCover = null;
          } else {
            _tmpCloudCover = (int) (_stmt.getLong(_columnIndexOfCloudCover));
          }
          final String _tmpWeatherCondition;
          if (_stmt.isNull(_columnIndexOfWeatherCondition)) {
            _tmpWeatherCondition = null;
          } else {
            _tmpWeatherCondition = _stmt.getText(_columnIndexOfWeatherCondition);
          }
          final String _tmpIconCode;
          if (_stmt.isNull(_columnIndexOfIconCode)) {
            _tmpIconCode = null;
          } else {
            _tmpIconCode = _stmt.getText(_columnIndexOfIconCode);
          }
          final long _tmpSunrise;
          _tmpSunrise = _stmt.getLong(_columnIndexOfSunrise);
          final long _tmpSunset;
          _tmpSunset = _stmt.getLong(_columnIndexOfSunset);
          final Long _tmpMoonrise;
          if (_stmt.isNull(_columnIndexOfMoonrise)) {
            _tmpMoonrise = null;
          } else {
            _tmpMoonrise = _stmt.getLong(_columnIndexOfMoonrise);
          }
          final Long _tmpMoonset;
          if (_stmt.isNull(_columnIndexOfMoonset)) {
            _tmpMoonset = null;
          } else {
            _tmpMoonset = _stmt.getLong(_columnIndexOfMoonset);
          }
          final Integer _tmpUvIndex;
          if (_stmt.isNull(_columnIndexOfUvIndex)) {
            _tmpUvIndex = null;
          } else {
            _tmpUvIndex = (int) (_stmt.getLong(_columnIndexOfUvIndex));
          }
          final Integer _tmpAirQuality;
          if (_stmt.isNull(_columnIndexOfAirQuality)) {
            _tmpAirQuality = null;
          } else {
            _tmpAirQuality = (int) (_stmt.getLong(_columnIndexOfAirQuality));
          }
          final Double _tmpPrecipitation1h;
          if (_stmt.isNull(_columnIndexOfPrecipitation1h)) {
            _tmpPrecipitation1h = null;
          } else {
            _tmpPrecipitation1h = _stmt.getDouble(_columnIndexOfPrecipitation1h);
          }
          final Double _tmpPrecipitation24h;
          if (_stmt.isNull(_columnIndexOfPrecipitation24h)) {
            _tmpPrecipitation24h = null;
          } else {
            _tmpPrecipitation24h = _stmt.getDouble(_columnIndexOfPrecipitation24h);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final long _tmpLastUpdated;
          _tmpLastUpdated = _stmt.getLong(_columnIndexOfLastUpdated);
          _result = new CurrentWeatherEntity(_tmpCityId,_tmpTemperature,_tmpFeelsLike,_tmpHumidity,_tmpWindSpeed,_tmpWindDirection,_tmpPressure,_tmpVisibility,_tmpCloudCover,_tmpWeatherCondition,_tmpIconCode,_tmpSunrise,_tmpSunset,_tmpMoonrise,_tmpMoonset,_tmpUvIndex,_tmpAirQuality,_tmpPrecipitation1h,_tmpPrecipitation24h,_tmpTimestamp,_tmpLastUpdated);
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
  public Flow<List<ForecastEntity>> getForecasts(final String cityId) {
    final String _sql = "SELECT * FROM forecast WHERE cityId = ? ORDER BY date ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"forecast"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (cityId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, cityId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfCityId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "cityId");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfHighTemp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "highTemp");
        final int _columnIndexOfLowTemp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lowTemp");
        final int _columnIndexOfDayCondition = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "dayCondition");
        final int _columnIndexOfNightCondition = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "nightCondition");
        final int _columnIndexOfDayIcon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "dayIcon");
        final int _columnIndexOfNightIcon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "nightIcon");
        final int _columnIndexOfHumidity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "humidity");
        final int _columnIndexOfWindSpeed = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "windSpeed");
        final int _columnIndexOfWindDirection = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "windDirection");
        final int _columnIndexOfPrecipitation = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "precipitation");
        final int _columnIndexOfPrecipitationProb = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "precipitationProb");
        final int _columnIndexOfSunrise = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sunrise");
        final int _columnIndexOfSunset = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sunset");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final List<ForecastEntity> _result = new ArrayList<ForecastEntity>();
        while (_stmt.step()) {
          final ForecastEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpCityId;
          if (_stmt.isNull(_columnIndexOfCityId)) {
            _tmpCityId = null;
          } else {
            _tmpCityId = _stmt.getText(_columnIndexOfCityId);
          }
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final double _tmpHighTemp;
          _tmpHighTemp = _stmt.getDouble(_columnIndexOfHighTemp);
          final double _tmpLowTemp;
          _tmpLowTemp = _stmt.getDouble(_columnIndexOfLowTemp);
          final String _tmpDayCondition;
          if (_stmt.isNull(_columnIndexOfDayCondition)) {
            _tmpDayCondition = null;
          } else {
            _tmpDayCondition = _stmt.getText(_columnIndexOfDayCondition);
          }
          final String _tmpNightCondition;
          if (_stmt.isNull(_columnIndexOfNightCondition)) {
            _tmpNightCondition = null;
          } else {
            _tmpNightCondition = _stmt.getText(_columnIndexOfNightCondition);
          }
          final String _tmpDayIcon;
          if (_stmt.isNull(_columnIndexOfDayIcon)) {
            _tmpDayIcon = null;
          } else {
            _tmpDayIcon = _stmt.getText(_columnIndexOfDayIcon);
          }
          final String _tmpNightIcon;
          if (_stmt.isNull(_columnIndexOfNightIcon)) {
            _tmpNightIcon = null;
          } else {
            _tmpNightIcon = _stmt.getText(_columnIndexOfNightIcon);
          }
          final Integer _tmpHumidity;
          if (_stmt.isNull(_columnIndexOfHumidity)) {
            _tmpHumidity = null;
          } else {
            _tmpHumidity = (int) (_stmt.getLong(_columnIndexOfHumidity));
          }
          final Double _tmpWindSpeed;
          if (_stmt.isNull(_columnIndexOfWindSpeed)) {
            _tmpWindSpeed = null;
          } else {
            _tmpWindSpeed = _stmt.getDouble(_columnIndexOfWindSpeed);
          }
          final Integer _tmpWindDirection;
          if (_stmt.isNull(_columnIndexOfWindDirection)) {
            _tmpWindDirection = null;
          } else {
            _tmpWindDirection = (int) (_stmt.getLong(_columnIndexOfWindDirection));
          }
          final Double _tmpPrecipitation;
          if (_stmt.isNull(_columnIndexOfPrecipitation)) {
            _tmpPrecipitation = null;
          } else {
            _tmpPrecipitation = _stmt.getDouble(_columnIndexOfPrecipitation);
          }
          final Integer _tmpPrecipitationProb;
          if (_stmt.isNull(_columnIndexOfPrecipitationProb)) {
            _tmpPrecipitationProb = null;
          } else {
            _tmpPrecipitationProb = (int) (_stmt.getLong(_columnIndexOfPrecipitationProb));
          }
          final Long _tmpSunrise;
          if (_stmt.isNull(_columnIndexOfSunrise)) {
            _tmpSunrise = null;
          } else {
            _tmpSunrise = _stmt.getLong(_columnIndexOfSunrise);
          }
          final Long _tmpSunset;
          if (_stmt.isNull(_columnIndexOfSunset)) {
            _tmpSunset = null;
          } else {
            _tmpSunset = _stmt.getLong(_columnIndexOfSunset);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          _item = new ForecastEntity(_tmpId,_tmpCityId,_tmpDate,_tmpHighTemp,_tmpLowTemp,_tmpDayCondition,_tmpNightCondition,_tmpDayIcon,_tmpNightIcon,_tmpHumidity,_tmpWindSpeed,_tmpWindDirection,_tmpPrecipitation,_tmpPrecipitationProb,_tmpSunrise,_tmpSunset,_tmpTimestamp);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getWeatherTimestamp(final String cityId,
      final Continuation<? super Long> $completion) {
    final String _sql = "SELECT timestamp FROM current_weather WHERE cityId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (cityId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, cityId);
        }
        final Long _result;
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null;
          } else {
            _result = _stmt.getLong(0);
          }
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
  public Object deleteCurrentWeather(final String cityId,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM current_weather WHERE cityId = ?";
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
  public Object deleteWeatherOlderThan(final long expiredTime,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM current_weather WHERE timestamp < ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, expiredTime);
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteForecasts(final String cityId, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM forecast WHERE cityId = ?";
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
  public Object deleteForecastsOlderThan(final long expiredTime,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM forecast WHERE timestamp < ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, expiredTime);
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object isCacheValid(final String cityId, final long cacheDuration,
      final Continuation<? super Boolean> $completion) {
    return WeatherDao.DefaultImpls.isCacheValid(WeatherDao_Impl.this, cityId, cacheDuration, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
