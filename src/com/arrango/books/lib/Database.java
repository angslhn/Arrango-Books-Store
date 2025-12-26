package com.arrango.books.lib;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvException;

public class Database {
    public static Connection getConnection() {
        Connection connection = null;

        try {
            Dotenv dotenv = Dotenv.load();

            String dbUrl = dotenv.get("DB_URL");
            String dbUsername = dotenv.get("DB_USERNAME");
            String dbPassword = dotenv.get("DB_PASSWORD");

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
        } catch (DotenvException e) {
            System.out.println(" [!] File .env tidak ditemukan atau tidak dapat dibaca!");
        } catch (ClassNotFoundException e) {
            System.out.println(" [!] Terjadi kesalahan pada driver koneksi!");
        } catch (SQLException e) {
            System.out.println(" [!] Koneksi ke database tidak valid!");
        }

        return connection;
    }
}
