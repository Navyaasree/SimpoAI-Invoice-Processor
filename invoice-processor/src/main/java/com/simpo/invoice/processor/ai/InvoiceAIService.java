
package com.simpo.invoice.processor.ai;

import com.simpo.invoice.processor.entity.Invoice;
import com.simpo.invoice.processor.repository.InvoiceRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class InvoiceAIService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceAIService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    // Simulated AI extraction
    public Invoice extractInvoiceData(Invoice invoice) {

        // Simulate AI processing delay
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Invoice processing interrupted.", e
            );
        }

        // Simulated extracted invoice details
        invoice.setVendorName("ABC Technologies Pvt Ltd");
        invoice.setAmount(new BigDecimal("12500.00"));
        invoice.setInvoiceDate(LocalDate.of(2026, 12, 5));

        // Simulated confidence scores
        invoice.setVendorConfidence(new BigDecimal("96.00"));
        invoice.setAmountConfidence(new BigDecimal("91.00"));
        invoice.setDateConfidence(new BigDecimal("85.00"));

        // Send invoice for human review
        invoice.setStatus("PENDING_REVIEW");

        return invoice;
    }

    // Process invoice in the background
    @Async
    public void processInvoiceAsync(Long invoiceId) {

        try {
            Invoice invoice = invoiceRepository.findById(invoiceId)
                    .orElseThrow(() ->
                            new IllegalArgumentException("Invoice not found")
                    );

            Invoice processedInvoice = extractInvoiceData(invoice);

            invoiceRepository.save(processedInvoice);

        } catch (Exception e) {
            System.err.println(
                    "Invoice processing failed: " + e.getMessage()
            );
        }
    }
}
