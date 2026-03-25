package com.example.weatherapp.data.local;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.example.weatherapp.data.local.dao.CityDao;
import com.example.weatherapp.data.local.dao.CityDao_Impl;
import com.example.weatherapp.data.local.dao.WeatherDao;
import com.example.weatherapp.data.local.dao.WeatherDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class WeatherDatabase_Impl extends WeatherDatabase {
  private volatile CityDao _cityDao;

  private volatile WeatherDao _weatherDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(1, "c47c82c14d9579d30a303e43aa1f3364", "800e9c55497a6c26e25e583aad032239") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `cities` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `country` TEXT NOT NULL, `adminArea` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `isCurrent` INTEGER NOT NULL, `addedAt` INTEGER NOT NULL, `orderIndex` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `current_weather` (`cityId` TEXT NOT NULL, `temperature` REAL NOT NULL, `feelsLike` REAL NOT NULL, `humidity` INTEGER NOT NULL, `windSpeed` REAL NOT NULL, `windDirection` INTEGER, `pressure` REAL NOT NULL, `visibility` INTEGER, `cloudCover` INTEGER, `weatherCondition` TEXT NOT NULL, `iconCode` TEXT NOT NULL, `sunrise` INTEGER NOT NULL, `sunset` INTEGER NOT NULL, `moonrise` INTEGER, `moonset` INTEGER, `uvIndex` INTEGER, `airQuality` INTEGER, `precipitation1h` REAL, `precipitation24h` REAL, `timestamp` INTEGER NOT NULL, `lastUpdated` INTEGER NOT NULL, PRIMARY KEY(`cityId`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `forecast` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cityId` TEXT NOT NULL, `date` TEXT NOT NULL, `highTemp` REAL NOT NULL, `lowTemp` REAL NOT NULL, `dayCondition` TEXT NOT NULL, `nightCondition` TEXT NOT NULL, `dayIcon` TEXT NOT NULL, `nightIcon` TEXT NOT NULL, `humidity` INTEGER, `windSpeed` REAL, `windDirection` INTEGER, `precipitation` REAL, `precipitationProb` INTEGER, `sunrise` INTEGER, `sunset` INTEGER, `timestamp` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c47c82c14d9579d30a303e43aa1f3364')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `cities`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `current_weather`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `forecast`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsCities = new HashMap<String, TableInfo.Column>(9);
        _columnsCities.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("country", new TableInfo.Column("country", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("adminArea", new TableInfo.Column("adminArea", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("isCurrent", new TableInfo.Column("isCurrent", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("addedAt", new TableInfo.Column("addedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCities.put("orderIndex", new TableInfo.Column("orderIndex", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCities = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCities = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCities = new TableInfo("cities", _columnsCities, _foreignKeysCities, _indicesCities);
        final TableInfo _existingCities = TableInfo.read(connection, "cities");
        if (!_infoCities.equals(_existingCities)) {
          return new RoomOpenDelegate.ValidationResult(false, "cities(com.example.weatherapp.data.local.entity.CityEntity).\n"
                  + " Expected:\n" + _infoCities + "\n"
                  + " Found:\n" + _existingCities);
        }
        final Map<String, TableInfo.Column> _columnsCurrentWeather = new HashMap<String, TableInfo.Column>(21);
        _columnsCurrentWeather.put("cityId", new TableInfo.Column("cityId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("temperature", new TableInfo.Column("temperature", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("feelsLike", new TableInfo.Column("feelsLike", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("humidity", new TableInfo.Column("humidity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("windSpeed", new TableInfo.Column("windSpeed", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("windDirection", new TableInfo.Column("windDirection", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("pressure", new TableInfo.Column("pressure", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("visibility", new TableInfo.Column("visibility", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("cloudCover", new TableInfo.Column("cloudCover", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("weatherCondition", new TableInfo.Column("weatherCondition", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("iconCode", new TableInfo.Column("iconCode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("sunrise", new TableInfo.Column("sunrise", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("sunset", new TableInfo.Column("sunset", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("moonrise", new TableInfo.Column("moonrise", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("moonset", new TableInfo.Column("moonset", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("uvIndex", new TableInfo.Column("uvIndex", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("airQuality", new TableInfo.Column("airQuality", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("precipitation1h", new TableInfo.Column("precipitation1h", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("precipitation24h", new TableInfo.Column("precipitation24h", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCurrentWeather.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCurrentWeather = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCurrentWeather = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCurrentWeather = new TableInfo("current_weather", _columnsCurrentWeather, _foreignKeysCurrentWeather, _indicesCurrentWeather);
        final TableInfo _existingCurrentWeather = TableInfo.read(connection, "current_weather");
        if (!_infoCurrentWeather.equals(_existingCurrentWeather)) {
          return new RoomOpenDelegate.ValidationResult(false, "current_weather(com.example.weatherapp.data.local.entity.CurrentWeatherEntity).\n"
                  + " Expected:\n" + _infoCurrentWeather + "\n"
                  + " Found:\n" + _existingCurrentWeather);
        }
        final Map<String, TableInfo.Column> _columnsForecast = new HashMap<String, TableInfo.Column>(17);
        _columnsForecast.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("cityId", new TableInfo.Column("cityId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("highTemp", new TableInfo.Column("highTemp", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("lowTemp", new TableInfo.Column("lowTemp", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("dayCondition", new TableInfo.Column("dayCondition", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("nightCondition", new TableInfo.Column("nightCondition", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("dayIcon", new TableInfo.Column("dayIcon", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("nightIcon", new TableInfo.Column("nightIcon", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("humidity", new TableInfo.Column("humidity", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("windSpeed", new TableInfo.Column("windSpeed", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("windDirection", new TableInfo.Column("windDirection", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("precipitation", new TableInfo.Column("precipitation", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("precipitationProb", new TableInfo.Column("precipitationProb", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("sunrise", new TableInfo.Column("sunrise", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("sunset", new TableInfo.Column("sunset", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForecast.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysForecast = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesForecast = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoForecast = new TableInfo("forecast", _columnsForecast, _foreignKeysForecast, _indicesForecast);
        final TableInfo _existingForecast = TableInfo.read(connection, "forecast");
        if (!_infoForecast.equals(_existingForecast)) {
          return new RoomOpenDelegate.ValidationResult(false, "forecast(com.example.weatherapp.data.local.entity.ForecastEntity).\n"
                  + " Expected:\n" + _infoForecast + "\n"
                  + " Found:\n" + _existingForecast);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "cities", "current_weather", "forecast");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "cities", "current_weather", "forecast");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(CityDao.class, CityDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WeatherDao.class, WeatherDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public CityDao cityDao() {
    if (_cityDao != null) {
      return _cityDao;
    } else {
      synchronized(this) {
        if(_cityDao == null) {
          _cityDao = new CityDao_Impl(this);
        }
        return _cityDao;
      }
    }
  }

  @Override
  public WeatherDao weatherDao() {
    if (_weatherDao != null) {
      return _weatherDao;
    } else {
      synchronized(this) {
        if(_weatherDao == null) {
          _weatherDao = new WeatherDao_Impl(this);
        }
        return _weatherDao;
      }
    }
  }
}
