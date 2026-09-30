package com.webstore.orderitems;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemId> {
    List<OrderItem> findOrderItemsByOrderId(Integer orderId);
}
