package com.database.model;

public interface Database {
	void connect();
    void executeQuery(String sql);

}
