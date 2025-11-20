package com.example.erp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.erp.model.SalesOrder;

public interface OrderRepository extends JpaRepository<SalesOrder, Long> {
    List<SalesOrder> findByCustomerId(Long customerId);
}
