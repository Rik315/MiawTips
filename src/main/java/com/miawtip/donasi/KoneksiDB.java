package com.miawtip.donasi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/miawtip_db";
        String user = "root";
        String password = "";
        return DriverManager.getConnection(url, user, password);
    }
}