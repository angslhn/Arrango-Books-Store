package com.arrango.books.object;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;

public class AdminViewOrder {
    private int orderId;
    private String customerName;
    private String titleBook;
    private int quantity;
    private Double price;
    private Double subtotalPerBook;
    private Double totalAmount;
    private Timestamp orderedAt;

    public AdminViewOrder() {}

    public AdminViewOrder(int orderId, String customerName, String titleBook, int quantity, Double price, Double subtotalBook, Double totalAmount, Timestamp orderedAt) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.titleBook = titleBook;
        this.quantity = quantity;
        this.price = price;
        this.subtotalPerBook = subtotalBook;
        this.totalAmount = totalAmount;
        this.orderedAt = orderedAt;
    }

    public int getOrderId() { return orderId; }

    public String getCustomerName() { return customerName; }

    public String getTitleBook() { return titleBook; }

    public Double getPrice() { return price; }

    public int getQuantity() { return quantity; }

    public Double getSubtotalPerBook() { return subtotalPerBook; }

    public Double getTotalAmount() { return totalAmount; }

    public Timestamp getOrderAt() { return orderedAt; }

    public String getFormattedDate() {
        if (orderedAt == null) return "-";

        return new SimpleDateFormat("dd-MM-yyyy HH:mm").format(orderedAt);
    }
}
