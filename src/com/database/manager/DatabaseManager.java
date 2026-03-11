package com.database.manager;
import com.database.factory.DatabaseFactory;
import com.database.model.Database;

public class DatabaseManager {
    private static DatabaseManager instance;
    private Database db;

    private DatabaseManager(String dbType) {
        this.db = DatabaseFactory.createDatabase(dbType);
        if (db != null) db.connect();
    }

    public static DatabaseManager getInstance(String dbType) {
        if (instance == null) {
            instance = new DatabaseManager(dbType);
        }
        return instance;
    }

    public void query(String sql) { db.executeQuery(sql); }
}