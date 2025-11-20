package com.example.erp.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import com.example.erp.repo.InvoiceRepository;
import com.example.erp.model.Invoice;

@Component
public class InvoiceScheduler {
    private final InvoiceRepository repo;
    public InvoiceScheduler(InvoiceRepository repo) { this.repo = repo; }

    // runs every day at midnight - for demo this is every minute (adjust as needed)
    @Scheduled(fixedRate = 24 * 60 * 60 * 1000)
    public void markOverdue() {
        repo.findAll().stream().filter(inv -> inv.getStatus() == Invoice.Status.PENDING)
            .forEach(inv -> {
                if (inv.getCreatedAt() != null && inv.getCreatedAt().isBefore(LocalDateTime.now().minusDays(30))) {
                    inv.setStatus(Invoice.Status.OVERDUE);
                    repo.save(inv);
                }
            });
    }
}
