package com.example.sim.internal;

import com.example.sim.domain.Order;
import com.example.sim.integration.ThirdPartyLogisticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class InternalService {

    private final InMemoryOrders orderStore = new InMemoryOrders();
    private final ThirdPartyLogisticsService logisticsService = new ThirdPartyLogisticsService();

    // ----------------------
    // Basic Order Operations
    // ----------------------

    // Create new order
    public Order createOrder(String productName, int quantity) {
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setProductName(productName);
        order.setQuantity(quantity);
        order.setStatus("CREATED");
        order.setCreatedAt(LocalDateTime.now());

        orderStore.save(order);
        return order;
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderStore.findAll();
    }

    // Get order by ID
    public Order getOrderById(String id) {
        return orderStore.findById(id).orElseThrow();
    }

    // ----------------------
    // 3PL Integration
    // ----------------------
    
    // Send order to 3PL (Ship)
    public Order sendOrderTo3PL(String orderId) {
        Order order = orderStore.findById(orderId).orElseThrow();
        order.setStatus("SENT_TO_3PL");

        Order shipment = logisticsService.sendOrderTo3PL(order);
        order.setTrackingId(shipment.getTrackingId());
        order.setStatus("SHIPPED");

        orderStore.save(order);
        return order;
    }

    // ----------------------
    // Dashboard Actions
    // ----------------------

    // Manage order
    public Order manageOrder(String orderId) {
        Order order = orderStore.findById(orderId).orElseThrow();
        order.setStatus("MANAGED"); // Example: mark as managed
        orderStore.save(order);
        return order;
    }

    // Allocate order
    public Order allocateOrder(String orderId) {
        Order order = orderStore.findById(orderId).orElseThrow();
        order.setWarehouse("WH-Allocated"); // Example allocation
        order.setStatus("ALLOCATED");
        orderStore.save(order);
        return order;
    }

    // Batch process multiple orders
    public List<Order> batchProcessOrders(List<String> orderIds) {
        List<Order> updatedOrders = new java.util.ArrayList<>();
        for (String id : orderIds) {
            Order order = orderStore.findById(id).orElseThrow();
            order.setStatus("BATCHED");
            orderStore.save(order);
            updatedOrders.add(order);
        }
        return updatedOrders;
    }

    // Get documents for an order
    public List<String> getDocumentsForOrder(String orderId) {
        // Return mock document list
        return java.util.Arrays.asList("Invoice.pdf", "PackingSlip.pdf");
    }

    // Import multiple orders
    public List<Order> importOrders(List<Order> ordersToImport) {
        for (Order o : ordersToImport) {
            o.setOrderId(UUID.randomUUID().toString());
            o.setStatus("CREATED");
            o.setCreatedAt(LocalDateTime.now());
            orderStore.save(o);
        }
        return ordersToImport;
    }

    // Update order options
    public Order updateOrderOptions(String orderId, Map<String,Object> options) {
        Order order = orderStore.findById(orderId).orElseThrow();
        order.setOptions(options); // Add a Map<String,Object> options field to Order class
        orderStore.save(order);
        return order;
    }
}
