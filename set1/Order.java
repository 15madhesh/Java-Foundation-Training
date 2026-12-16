package com.hexaware.set1;

import java.time.LocalDateTime;

public class Order {
    public  int orderid;
    public int customerid;
    public double amount;
    public LocalDateTime createdAt;

    Order(int orderid, int customerid, double amount, LocalDateTime createdAt){
        this.customerid = customerid;
        this.orderid = orderid;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public Order(Order order) {
        if (order != null) {
            this.orderid = order.orderid;
            this.customerid = order.customerid;
            this.amount = order.amount;
            this.createdAt = order.createdAt;
        }
    }

    public int getOrderId() { return orderid; }
    public void setOrderId(int orderId) { this.orderid = orderId; }

    public int getCustomerId() { return customerid; }
    public void setCustomerId(int customerId) { this.customerid = customerId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public void display(){
        System.out.println("Order Id : "+orderid+" Customer Id : "+customerid+" Amount : "+amount+" Created At : "+createdAt);
    }
}
