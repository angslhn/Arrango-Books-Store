package com.arrango.books.model;

import com.arrango.books.lib.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderDetailModel {
    private final int id;
    private final int orderId;
    private final int bookId;
    private final int quantity;
    private final Double priceAtPurchase;

    private static final Connection mysql = Database.getConnection();

    public OrderDetailModel(int id, int orderId, int bookId, int quantity, Double priceAtPurchase) {
        this.id = id;
        this.orderId = orderId;
        this.bookId = bookId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public int getId() { return id; }
    public int getOrderId() { return orderId; }
    public int getQuantity() { return quantity; }
    public int getBookId() { return bookId; }
    public Double getPriceAtPurchase() { return priceAtPurchase; }

    public static ArrayList<OrderDetailModel> get() {
        ArrayList<OrderDetailModel> listOrderDetail = new ArrayList<>();

        String sql = "SELECT * FROM order_details ";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                OrderDetailModel orderDetail = new OrderDetailModel(
                        resultSet.getInt("id"),
                        resultSet.getInt("order_id"),
                        resultSet.getInt("book_id"),
                        resultSet.getInt("quantity"),
                        resultSet.getDouble("price_at_purchase")
                );

                listOrderDetail.add(orderDetail);
            }

        } catch (SQLException e) {
            System.out.println(" [!] Terjadi kesalahan saat mengambil data");
        }

        return listOrderDetail;
    }

    public static void create(int orderId, int bookId, int quantity, Double priceAtPurchase) {
        String sql = "INSERT INTO order_details (order_id, book_id, quantity, price_at_purchase) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setInt(1, orderId);
            statement.setInt(2, bookId);
            statement.setInt(3, quantity);
            statement.setDouble(4, priceAtPurchase);

            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("\n [x] Gagal menambahkan detail pesanan buku");
        }
    }
}
