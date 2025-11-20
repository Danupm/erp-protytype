package com.example.erp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.erp.model.Invoice;
import com.example.erp.model.Invoice.Status;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findByStatus(Status status);
}
