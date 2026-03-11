package com.database.model;

public class MySqlDatabase implements Database{
	public void connect() { System.out.println("Kết nối MySQL thành công!"); }
    public void executeQuery(String sql) { System.out.println("MySQL thực thi: " + sql); }
}
