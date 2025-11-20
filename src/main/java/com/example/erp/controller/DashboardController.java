package com.example.erp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

import com.example.erp.repo.*;

import org.springframework.stereotype.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final OrderRepository orderRepo;
    private final InvoiceRepository invoiceRepo;
    private final ProductRepository productRepo;

    public DashboardController(OrderRepository orderRepo, InvoiceRepository invoiceRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.invoiceRepo = invoiceRepo;
        this.productRepo = productRepo;
    }

    @GetMapping("/summary")
    public Map<String, Object> summary() {
        long totalOrders = orderRepo.count();
        long pendingInvoices = invoiceRepo.findByStatus(com.example.erp.model.Invoice.Status.PENDING).size();
        long lowStock = productRepo.findAll().stream().filter(p->p.getStock() < p.getReorderLevel()).count();
        return Map.of(
            "totalOrders", totalOrders,
            "pendingInvoices", pendingInvoices,
            "lowStockProducts", lowStock
        );
    }
}
