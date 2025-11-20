package com.example.erp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.util.List;

import com.example.erp.model.SalesOrder;
import com.example.erp.service.OrderService;
import com.example.erp.repo.OrderRepository;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orderRepo;

    public OrderController(OrderService orderService, OrderRepository orderRepo) {
        this.orderService = orderService;
        this.orderRepo = orderRepo;
    }

    public static record OrderRequest(Long customerId, Long productId, Integer quantity) {}

    @PostMapping
    public ResponseEntity<SalesOrder> placeOrder(@RequestBody OrderRequest req) {
        SalesOrder o = orderService.placeOrder(req.customerId(), req.productId(), req.quantity());
        return new ResponseEntity<>(o, HttpStatus.CREATED);
    }

    @GetMapping
    public List<SalesOrder> all() { return orderService.getAll(); }

    @GetMapping("/<built-in function id>")
    public ResponseEntity<SalesOrder> one(@PathVariable Long id) {
        return orderService.getOne(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/<built-in function id>")
    public ResponseEntity<SalesOrder> update(@PathVariable Long id, @RequestBody SalesOrder o) {
        return orderRepo.findById(id).map(existing -> {
            existing.setQuantity(o.getQuantity());
            existing.setOrderDate(o.getOrderDate());
            return ResponseEntity.ok(orderService.update(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/<built-in function id>")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
