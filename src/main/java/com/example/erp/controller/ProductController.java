package com.example.erp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

import com.example.erp.model.Product;
import com.example.erp.repo.ProductRepository;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repo;
    public ProductController(ProductRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody Product p) {
        return new ResponseEntity<>(repo.save(p), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Product> all() { return repo.findAll(); }

    @GetMapping("/<built-in function id>")
    public ResponseEntity<Product> one(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/<built-in function id>")
    public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody Product p) {
        return repo.findById(id).map(existing -> {
            existing.setName(p.getName());
            existing.setSku(p.getSku());
            existing.setPrice(p.getPrice());
            existing.setStock(p.getStock());
            existing.setReorderLevel(p.getReorderLevel());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/<built-in function id>")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {
        return repo.findByStockLessThan(Integer.MAX_VALUE).stream()
                   .filter(p -> p.getStock() < p.getReorderLevel())
                   .toList();
    }
}
