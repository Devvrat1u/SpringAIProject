package com.springai.springaifirstproject.Order;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;


@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    String order_id;
    String customer_name;
    String product_name;
    String order_status;
    LocalDate expected_delivery;

    public OrderEntity() {
    }

    public OrderEntity(String order_id, String customer_name, String product_name, String order_status, LocalDate expected_delivery) {
        this.order_id = order_id;
        this.customer_name = customer_name;
        this.product_name = product_name;
        this.order_status = order_status;
        this.expected_delivery = expected_delivery;
    }

    public String getOrder_id() {
        return order_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getProduct_name() {
        return product_name;
    }

    public String getOrder_status() {
        return order_status;
    }

    public LocalDate getExpected_delivery() {
        return expected_delivery;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }

    public void setExpected_delivery(LocalDate expected_delivery) {
        this.expected_delivery = expected_delivery;
    }
}
