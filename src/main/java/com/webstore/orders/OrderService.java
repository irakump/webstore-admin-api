package com.webstore.orders;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderStatusHistoryRepository orderStatusHistoryRepository;

    public OrderService(OrderRepository orderRepository,
                        OrderStatusHistoryRepository orderStatusHistoryRepository) {
        this.orderRepository = orderRepository;
        this.orderStatusHistoryRepository = orderStatusHistoryRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Integer id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<Order> getOrdersByCustomerId(Integer customerId) {
        return orderRepository.findOrdersByCustomerId(customerId);
    }

    public List<Order> getOrdersByOrderDate(LocalDate orderDate) {
        LocalDateTime start = orderDate.atStartOfDay();
        LocalDateTime end = orderDate.plusDays(1).atStartOfDay();
        return orderRepository.findOrdersByOrderDateGreaterThanEqualAndOrderDateLessThan(start, end);
    }

    public List<Order> getOrdersByDeliveryDate(LocalDate deliveryDate) {
        LocalDateTime start = deliveryDate.atStartOfDay();
        LocalDateTime end = deliveryDate.plusDays(1).atStartOfDay();
        return orderRepository.findOrdersByDeliveryDateGreaterThanEqualAndDeliveryDateLessThan(start, end);
    }

    public List<Order> getOrdersByStatus(String status) {
        // Convert String to OrderStatus enum to allow lowercase status in the URL
        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
        return orderRepository.findOrdersByStatus(orderStatus);
    }

    public List<OrderStatusHistory> getOrderStatusHistory(Integer orderId) {
        return orderStatusHistoryRepository.findByOrderIdOrderByIdAsc(orderId);
    }

    public Order addOrder(Order order) {
        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDateTime.now());
        }

        if (order.getStatus() == null) {
            order.setStatus(OrderStatus.NEW);
        }

        return orderRepository.save(order);
    }

    public Order updateOrderStatus(Integer id, String status) {
        Order existingOrder = this.getOrderById(id);
        OrderStatus orderStatus = OrderStatus.valueOf(
                // convert str status to ENUM and trim
                status.replace("\"", "").trim().toUpperCase()
        );

        existingOrder.setStatus(orderStatus);    // update status

        return orderRepository.save(existingOrder);
    }

}
