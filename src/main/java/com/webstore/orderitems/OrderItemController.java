package com.webstore.orderitems;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orderitems")
public class OrderItemController {
    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    /**
     * Gets all orderItems of an order by orderId
     * @param orderId the ID of an order to get orderItems
     * @return a List of orderItems
     */
    @GetMapping("/{orderId}")
    public List<OrderItem> getOrderItemsByOrderId(@PathVariable Integer orderId) {
        return orderItemService.getOrderItemsByOrderId(orderId);
    }

    /**
     * Creates new OrderItem
     * @param orderItem the OrderItem to create (with parameters orderId, productId, quantity and unitPrice)
     * @return an HTTP response containing the created OrderItem
     */
    @PostMapping("")
    public ResponseEntity<OrderItem> addOrderItem(@RequestBody OrderItem orderItem) {
        OrderItem createdOrderItem = orderItemService.addOrderItem(orderItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrderItem);
    }


}
