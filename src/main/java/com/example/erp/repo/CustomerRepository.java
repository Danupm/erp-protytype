package com.example.erp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.erp.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
