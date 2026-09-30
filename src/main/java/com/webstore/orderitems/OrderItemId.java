package com.webstore.orderitems;

import java.io.Serializable;
import java.util.Objects;

// Class for OrderItems composite key
public class OrderItemId implements Serializable {
    private Integer orderId;
    private Integer productId;

    // Default constructor for JPA
    public OrderItemId() {
    }

    public OrderItemId(Integer orderId, Integer productId) {
        this.orderId = orderId;
        this.productId = productId;
    }

    // Checks if two objects represent the same OrderItemId (if orderId and productId are the same)
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderItemId that = (OrderItemId) o;
        return Objects.equals(orderId, that.orderId) && Objects.equals(productId, that.productId);
    }

    // Creates a hash code for the OrderItemId object
    @Override
    public int hashCode() {
        return Objects.hash(orderId, productId);
    }
}
