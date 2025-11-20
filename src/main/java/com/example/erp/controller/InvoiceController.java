package com.example.erp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.time.LocalDateTime;

import com.example.erp.model.*;
import com.example.erp.repo.*;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {
    private final InvoiceRepository repo;
    private final OrderRepository orderRepo;

    public InvoiceController(InvoiceRepository repo, OrderRepository orderRepo) {
        this.repo = repo;
        this.orderRepo = orderRepo;
    }

    @PostMapping
    public ResponseEntity<Invoice> create(@RequestBody Invoice invoice) {
        invoice.setCreatedAt(LocalDateTime.now());
        return new ResponseEntity<>(repo.save(invoice), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Invoice> all() { return repo.findAll(); }

    @GetMapping("/<built-in function id>")
    public ResponseEntity<Invoice> one(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/<built-in function id>")
    public ResponseEntity<Invoice> update(@PathVariable Long id, @RequestBody Invoice inv) {
        return repo.findById(id).map(existing -> {
            existing.setStatus(inv.getStatus());
            existing.setAmount(inv.getAmount());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/<built-in function id>")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pending")
    public List<Invoice> pending() { return repo.findByStatus(Invoice.Status.PENDING); }

    @GetMapping("/overdue")
    public List<Invoice> overdue() { return repo.findByStatus(Invoice.Status.OVERDUE); }
}
