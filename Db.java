package com.travel.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Db {
    private Db() {}

    public static Connection getConnection() throws SQLException {
        String url = System.getenv("TRAVEL_DB_URL");
        String user = System.getenv("TRAVEL_DB_USER");
        String password = System.getenv("TRAVEL_DB_PASSWORD");

        if (url == null || user == null || password == null) {
            throw new SQLException("Missing TRAVEL_DB_URL, TRAVEL_DB_USER or TRAVEL_DB_PASSWORD.");
        }
        return DriverManager.getConnection(url, user, password);
    }
}
