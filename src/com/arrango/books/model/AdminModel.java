package com.arrango.books.model;

import com.arrango.books.lib.Database;

import java.sql.*;

public class AdminModel {
    private int id;
    private String username;
    private String password;
    private Timestamp created_at;
    private Timestamp updated_at;

    private static final Connection mysql = Database.getConnection();

    public AdminModel() {}

    public AdminModel(int id, String username, String password, Timestamp created_at, Timestamp updated_at) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Timestamp getCreated_at() { return created_at; }

    public Timestamp getUpdated_at() { return updated_at; }

    public static AdminModel findByUsername(String username) {
        String sql = "SELECT * FROM admins WHERE username = ?";

        AdminModel admin = null;

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setString(1, username);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                admin = new AdminModel(
                        resultSet.getInt("id"),
                        resultSet.getString("username"),
                        resultSet.getString("password"),
                        resultSet.getTimestamp("created_at"),
                        resultSet.getTimestamp("updated_at")
                );
            }
        } catch (SQLException e) {
            System.out.println(" [!] Terjadi kesalahan saat mencari data admin");
        }

        return admin;
    }
}
