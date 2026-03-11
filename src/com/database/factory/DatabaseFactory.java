package com.database.factory;
import com.database.model.*;

public class DatabaseFactory {
    public static Database createDatabase(String type) {
        if (type.equalsIgnoreCase("MYSQL")) return (Database) new MySqlDatabase();
        if (type.equalsIgnoreCase("POSTGRES")) return new PostgreSqlDatabase();
        return null;
    }
}