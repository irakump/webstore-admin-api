package com.webstore.orders;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService service) {
        this.orderService = service;
    }

    /**
     * Gets all orders
     * @return a List of orders
     */
    @GetMapping("")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    /**
     * Gets an order by id
     * @param id the ID of an order to get
     * @return an HTTP response containing the order
     */
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Integer id) {
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    /**
     * Gets all orders of a customer
     * @param customerId the ID of a customer whose orders are retrieved
     * @return a List of orders
     */
    @GetMapping("/customer/{customerId}")
    public List<Order> getOrdersByCustomerId(@PathVariable Integer customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }

    /**
     * Gets all orders by order date
     * @param orderDate the date to get orders as LocalDate form like YYYY-MM-DD (2025-04-21)
     * @return a List of orders
     */
    @GetMapping("/order-date/{orderDate}")
    public List<Order> getOrdersByOrderDate(@PathVariable LocalDate orderDate){
        return orderService.getOrdersByOrderDate(orderDate);
    }

    /**
     * Gets all orders by delivery date
     * @param deliveryDate the date to get orders as LocalDate form like YYYY-MM-DD (2025-04-21)
     * @return a List of orders
     */
    @GetMapping("/delivery-date/{deliveryDate}")
    public List<Order> getOrdersByDeliveryDate(@PathVariable LocalDate deliveryDate){
        return orderService.getOrdersByDeliveryDate(deliveryDate);
    }

    /**
     * Gets orders by status
     * @param status a status of orders to get: "new", "shipped" or "cancelled"
     * @return a List of orders
     */
    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(@PathVariable String status) {
        return orderService.getOrdersByStatus(status);
    }

    /**
     * Creates new order
     * @param order the Order entity to create
     * @return an HTTP response containing the created order
     */
    @PostMapping("")
    public ResponseEntity<Order> addOrder(@RequestBody Order order) {
        Order createdOrder = orderService.addOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    /**
     * Updates the status of an existing order
     * @param id the ID of an order to update
     * @param status the OrderStatus to update: NEW, SHIPPED or CANCELLED
     * @return the updated order
     */
    @PutMapping("/{id}")
    public Order updateOrderStatus(@PathVariable Integer id, @RequestBody String status) {
        return orderService.updateOrderStatus(id, status);
    }

    /**
     * Gets the status history for an order
     * @param id the ID of the order whose status history is retrieved
     * @return a List of status history entries, ordered oldest first
     */
    @GetMapping("/{id}/status-history")
    public List<OrderStatusHistory> getOrderStatusHistory(@PathVariable Integer id) {
        return orderService.getOrderStatusHistory(id);
    }

}
