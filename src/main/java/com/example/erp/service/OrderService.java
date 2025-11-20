package com.example.erp.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.example.erp.model.*;
import com.example.erp.repo.*;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;
    private final InvoiceRepository invoiceRepo;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo,
                        CustomerRepository customerRepo, InvoiceRepository invoiceRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.customerRepo = customerRepo;
        this.invoiceRepo = invoiceRepo;
    }

    @Transactional
    public SalesOrder placeOrder(Long customerId, Long productId, Integer qty) {
        Customer customer = customerRepo.findById(customerId)
            .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        Product product = productRepo.findById(productId)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (product.getStock() < qty) {
            throw new IllegalArgumentException("Insufficient stock");
        }

        product.setStock(product.getStock() - qty);
        productRepo.save(product);

        SalesOrder order = new SalesOrder();
        order.setCustomer(customer);
        order.setProduct(product);
        order.setQuantity(qty);
        order.setOrderDate(LocalDateTime.now());
        order = orderRepo.save(order);

        // create invoice (pending)
        Invoice invoice = new Invoice();
        invoice.setOrder(order);
        invoice.setAmount(product.getPrice() * qty);
        invoice.setStatus(Invoice.Status.PENDING);
        invoice.setCreatedAt(LocalDateTime.now());
        invoiceRepo.save(invoice);

        // Note: email sending would be here (not implemented)
        return order;
    }

    public List<SalesOrder> getAll() { return orderRepo.findAll(); }
    public Optional<SalesOrder> getOne(Long id) { return orderRepo.findById(id); }
    public void delete(Long id) { orderRepo.deleteById(id); }
    public SalesOrder update(SalesOrder o) { return orderRepo.save(o); }
}
