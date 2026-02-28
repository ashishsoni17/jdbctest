package com;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3310/student_details?user=root&password=root";
        return DriverManager.getConnection(url);
    }
}