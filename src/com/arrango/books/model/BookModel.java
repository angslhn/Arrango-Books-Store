package com.arrango.books.model;

import java.sql.*;
import java.util.ArrayList;

import com.arrango.books.lib.Database;

public class BookModel {
    private int id;
    private String title;
    private String author;
    private String publisher;
    private int publicationYear;
    private String description;
    private double price;
    private int stock;

    private static final Connection mysql = Database.getConnection();

    public BookModel() {}

    public BookModel(int id, String title, String author, String publisher, int publicationYear, String description, double price, int stock) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public static ArrayList<BookModel> get() {
        ArrayList<BookModel> listBooks = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                BookModel book = new BookModel(
                    resultSet.getInt("id"),
                    resultSet.getString("title"),
                    resultSet.getString("author"),
                    resultSet.getString("publisher"),
                    resultSet.getInt("publication_year"),
                    resultSet.getString("description"),
                    resultSet.getDouble("price"),
                    resultSet.getInt("stock")
                );

                listBooks.add(book);
            }
        } catch (SQLException _) {
            System.out.println(" [!] Terjadi kesalahan saat mengambil data");
        }

        return listBooks;
    }

    public static ArrayList<BookModel> getRandom() {
        ArrayList<BookModel> listBooks = new ArrayList<>();

        String sql = "SELECT * FROM books WHERE stock > 0 ORDER BY RAND() LIMIT 5";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                BookModel book = new BookModel(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getString("publisher"),
                        resultSet.getInt("publication_year"),
                        resultSet.getString("description"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("stock")
                );

                listBooks.add(book);
            }
        } catch (SQLException _) {
            System.out.println(" [!] Terjadi kesalahan saat mengambil data");
        }

        return listBooks;
    }

    public static ArrayList<BookModel> search(String keyword) {
        ArrayList<BookModel> listBooks = new ArrayList<>();

        String sql = "SELECT * FROM books WHERE (id LIKE ? OR title LIKE ? OR author LIKE ?) AND stock > 0";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            String searchPattern = "%" + keyword + "%";

            statement.setString(1, searchPattern);
            statement.setString(2, searchPattern);
            statement.setString(3, searchPattern);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                BookModel book = new BookModel(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getString("publisher"),
                        resultSet.getInt("publication_year"),
                        resultSet.getString("description"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("stock")
                );

                listBooks.add(book);
            }
        } catch (SQLException _) {
            System.out.println("\n [!] Terjadi kesalahan saat pencarian data");
        }

        return listBooks;
    }

    public static void create(BookModel book) {
        String sql = "INSERT INTO books (title, author, publisher, publication_year, description, price, stock) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setString(1, book.title);
            statement.setString(2, book.author);
            statement.setString(3, book.publisher);
            statement.setInt(4, book.publicationYear);
            statement.setString(5, book.description);
            statement.setDouble(6, book.price);
            statement.setInt(7, book.stock);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) System.out.println("\n  [> Data buku berhasil ditambahkan");
        } catch (SQLException _) {
            System.out.println("\n [x] Gagal menyimpan data ke database");
        }
    }

    public static boolean update(int id, String field, String value) {
        String sql = "UPDATE books SET " + field + " = ? WHERE id = ?";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setString(1, value);
            statement.setInt(2, id);

            int rowsAffected = statement.executeUpdate();

            return rowsAffected > 0;
        } catch (SQLException _) {
            System.out.println("\n [x] Gagal memperbarui data baru dari field dipilih");
            return false;
        }
    }

    public static void delete(int id) {
        String sql = "DELETE FROM books WHERE id = ?";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setInt(1, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\n  [> Penghapusan data buku berhasil");
            }
        } catch (SQLException e) {
            System.out.println(e);
            System.out.println("\n [x] Gagal menghapus data dari database");
        }
    }

    public static ArrayList<BookModel> findByCategory(String category, String identifier) {
        if (!category.matches("id|title|author|publication_year")) {
            return null;
        }

        ArrayList<BookModel> listBooks = new ArrayList<>();

        String sql = "SELECT * FROM books WHERE " + category + " = ?";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            if (category.equals("id") || category.equals("publication_year")) {
                statement.setInt(1, Integer.parseInt(identifier));
            } else {
                statement.setString(1, identifier);
            }

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                BookModel book = new BookModel(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getString("publisher"),
                        resultSet.getInt("publication_year"),
                        resultSet.getString("description"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("stock")
                );

                listBooks.add(book);
            }
        } catch (SQLException _) {
            System.out.println(" [x] Gagal mencari data buku dari database");
        }

        return listBooks;
    }
}
