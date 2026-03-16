package com.library;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/library_db";
    private static final String USER = "hatetape"; // твій PostgreSQL юзер
    private static final String PASSWORD = "dimatape088"; // твій пароль (якщо є)

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
