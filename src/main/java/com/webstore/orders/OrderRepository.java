package com.webstore.orders;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findOrdersByCustomerId(Integer customerId);
    List<Order> findOrdersByOrderDateGreaterThanEqualAndOrderDateLessThan(LocalDateTime start, LocalDateTime end);
    List<Order> findOrdersByDeliveryDateGreaterThanEqualAndDeliveryDateLessThan(LocalDateTime start, LocalDateTime end);
    List<Order> findOrdersByStatus(OrderStatus status);
}
