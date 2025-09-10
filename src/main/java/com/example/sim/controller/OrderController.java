package com.example.sim.controller;

import com.example.sim.domain.Order;
import com.example.sim.internal.InternalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private InternalService internalService;

    // ----------------------
    // CRUD & Dashboard Endpoints
    // ----------------------

    // Get all orders
    @GetMapping
    public List<Order> getAllOrders() {
        return internalService.getAllOrders();
    }

    // Create a new order
    @PostMapping
    public Order createOrder(@RequestParam String product,
                             @RequestParam int quantity) {
        return internalService.createOrder(product, quantity);
    }

    // Ship order
    @PostMapping("/{id}/ship")
    public Order shipOrder(@PathVariable String id) {
        return internalService.sendOrderTo3PL(id);
    }

    // Manage order
    @PostMapping("/{id}/manage")
    public Order manageOrder(@PathVariable String id) {
        return internalService.manageOrder(id);
    }

    // Allocate order
    @PostMapping("/{id}/allocate")
    public Order allocateOrder(@PathVariable String id) {
        return internalService.allocateOrder(id);
    }

    // Batch process
    @PostMapping("/batch")
    public List<Order> batchProcess(@RequestBody List<String> orderIds) {
        return internalService.batchProcessOrders(orderIds);
    }

    // Get documents for an order
    @GetMapping("/{id}/documents")
    public List<String> getDocuments(@PathVariable String id) {
        return internalService.getDocumentsForOrder(id);
    }

    // Import orders
    @PostMapping("/import")
    public List<Order> importOrders(@RequestBody List<Order> orders) {
        return internalService.importOrders(orders);
    }

    // Update order options
    @PostMapping("/{id}/options")
    public Order updateOptions(@PathVariable String id, @RequestBody Map<String,Object> options) {
        return internalService.updateOrderOptions(id, options);
    }
}
