package com.arrango.books.model;

import com.arrango.books.object.AdminViewOrder;
import com.arrango.books.lib.Database;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class OrderModel {
    private int id;
    private String customerName;
    private String orderToken;
    private String status;
    private Double totalAmount;
    private String orderedAt;

    private static final Connection mysql = Database.getConnection();

    public OrderModel() {}

    public OrderModel(int id, String customerName, String orderToken, String status, Double totalAmount, String orderedAt) {
        this.id = id;
        this.customerName = customerName;
        this.orderToken = orderToken;
        this.status = status;
        this.totalAmount = totalAmount;
        this.orderedAt = orderedAt;
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getOrderToken() { return orderToken; }
    public String getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }
    public String getOrderedAt() { return orderedAt; }

    public static void create(int bookId, String customerName, String orderToken, int quantity, Double price) {
        String sql = "INSERT INTO orders (customer_name, order_token, total_amount, ordered_at) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            statement.setString(1, customerName);
            statement.setString(2, orderToken);
            statement.setDouble(3, quantity * price);
            statement.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));

            int affectedRow = statement.executeUpdate();

            if (affectedRow == 0) {
                System.out.println("\n [!] Gagal membuat pesanan buku");
                return;
            };

            ResultSet key = statement.getGeneratedKeys();

            if (key.next()) {
                OrderDetailModel.create(key.getInt(1), bookId, quantity, price);
            }

            System.out.println("\n  [> Silahkan ke kasir dan berikan kode pesanan untuk melakukan pembayaran,");
            System.out.println("  [> Setelah itu kasir akan memberikan buku sesuai dengan pesanan Anda.");
        } catch (SQLException e) {
            System.out.println("\n [!] Terjadi kesalahan saat membuat pesanan buku");
        }
    }

    private static String queryOrderDetail(String field) {
        return "SELECT " +
                "   orders.id AS order_id, " +
                "   orders.ordered_at AS ordered_at, " +
                "   orders.customer_name AS customer_name, " +
                "   books.title AS book_title, " +
                "   order_details.quantity AS quantity, " +
                "   order_details.price_at_purchase AS price, " +
                "   (order_details.quantity * order_details.price_at_purchase) AS subtotal_book, " +
                "   orders.total_amount AS total_amount " +
                "FROM orders " +
                "JOIN order_details ON orders.id = order_details.order_id " +
                "JOIN books ON order_details.book_id = books.id " +
                "WHERE orders." + field + " = ? " +
                "ORDER BY orders.ordered_at ASC " +
                "LIMIT ?";
    }

    public static ArrayList<AdminViewOrder> findByStatus(String status, int limit) {
        ArrayList<AdminViewOrder> listOrders = new ArrayList<>();

        String sql = queryOrderDetail("status");

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setString(1, status);
            statement.setInt(2, limit);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                AdminViewOrder order = new AdminViewOrder(
                        resultSet.getInt("order_id"),
                        resultSet.getString("customer_name"),
                        resultSet.getString("book_title"),
                        resultSet.getInt("quantity"),
                        resultSet.getDouble("price"),
                        resultSet.getDouble("subtotal_book"),
                        resultSet.getDouble("total_amount"),
                        resultSet.getTimestamp("ordered_at")
                );

                listOrders.add(order);
            }

        } catch (SQLException e) {
            System.out.println("\n [!] Tidak dapat menemukan riwayat pemesanan buku");
        }

        return listOrders;
    }

    public static AdminViewOrder findByToken(String orderToken) {
        AdminViewOrder order = null;

        String sql = queryOrderDetail("order_token");

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setString(1, orderToken);
            statement.setInt(2, 1);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                order = new AdminViewOrder(
                        resultSet.getInt("order_id"),
                        resultSet.getString("customer_name"),
                        resultSet.getString("book_title"),
                        resultSet.getInt("quantity"),
                        resultSet.getDouble("price"),
                        resultSet.getDouble("subtotal_book"),
                        resultSet.getDouble("total_amount"),
                        resultSet.getTimestamp("ordered_at"));
            }
        } catch (SQLException e) {
            System.out.println(" [!] Terjadi kesalahan saat mengambil data");
        }

        return order;
    }

    public static boolean updateStatus(int id, String status) {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";

        try {
            PreparedStatement statement = mysql.prepareStatement(sql);

            statement.setString(1, status.toLowerCase());
            statement.setInt(2, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) { return true; }
        } catch (SQLException e) {
            System.out.println(" [!] Terjadi kesalahan saat memperbarui status");
        }

        return false;
    }
}
