package com.database.model;

public class PostgreSqlDatabase implements Database {
    @Override
    public void connect() { System.out.println("Kết nối PostgreSQL thành công!"); }
    @Override
    public void executeQuery(String sql) { System.out.println("PostgreSQL thực thi: " + sql); }
}