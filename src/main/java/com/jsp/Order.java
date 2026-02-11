package com.jsp;

public class Order {
    private int orderId;
    private String productName;
    private Customer customer;

    public Order(int orderId, String productName, Customer customer) {
        this.orderId = orderId;
        this.productName = productName;
        this.customer = customer;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getProductName() {
        return productName;
    }

    public Customer getCustomer() {
        return customer;
    }
}
