package com.example.erp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.erp.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByStockLessThan(Integer level);
}
