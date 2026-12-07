
package com.simpo.invoice.processor.service;

import com.simpo.invoice.processor.ai.InvoiceAIService;
import com.simpo.invoice.processor.entity.Invoice;
import com.simpo.invoice.processor.repository.InvoiceRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceAIService invoiceAIService;

    public InvoiceService(
            InvoiceRepository invoiceRepository,
            InvoiceAIService invoiceAIService) {

        this.invoiceRepository = invoiceRepository;
        this.invoiceAIService = invoiceAIService;
    }

    // Get all invoices
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    // Get invoice by ID
    public Optional<Invoice> getInvoiceById(Long id) {
        return invoiceRepository.findById(id);
    }

    // Save invoice
    public Invoice saveInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }

    // Delete invoice
    public void deleteInvoice(Long id) {
        invoiceRepository.deleteById(id);
    }

    // Upload invoice file
    public Invoice uploadInvoice(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select a file.");
        }

        String originalFileName = file.getOriginalFilename();

        if (originalFileName == null || originalFileName.isBlank()) {
            throw new IllegalArgumentException("Invalid file name.");
        }

        String extension = originalFileName.substring(
                originalFileName.lastIndexOf('.') + 1
        ).toLowerCase();

        if (!extension.equals("pdf")
                && !extension.equals("jpg")
                && !extension.equals("jpeg")
                && !extension.equals("png")) {

            throw new IllegalArgumentException(
                    "Only PDF, JPG, JPEG and PNG files are allowed."
            );
        }

        // Create uploads directory
        Path uploadDirectory = Path.of("uploads");
        Files.createDirectories(uploadDirectory);

        // Generate unique file name
        String uniqueFileName = UUID.randomUUID() + "." + extension;

        Path filePath = uploadDirectory.resolve(uniqueFileName);

        // Store uploaded file
        Files.write(filePath, file.getBytes());

        // Create invoice record
        Invoice invoice = new Invoice();

        invoice.setOriginalFileName(originalFileName);
        invoice.setStoredFilePath(filePath.toString());
        invoice.setStatus("PROCESSING");

        // Save invoice in database
        Invoice savedInvoice = invoiceRepository.save(invoice);

        // Start background AI processing
        invoiceAIService.processInvoiceAsync(savedInvoice.getId());

        return savedInvoice;
    }

    // Update invoice details after human review
    public Invoice reviewInvoice(Long id, Invoice updatedInvoice) {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invoice not found.")
                );

        if (!"PENDING_REVIEW".equals(invoice.getStatus())) {
            throw new IllegalArgumentException(
                    "Only invoices pending review can be edited."
            );
        }

        if (updatedInvoice == null
                || updatedInvoice.getVendorName() == null
                || updatedInvoice.getVendorName().isBlank()) {
            throw new IllegalArgumentException(
                    "Vendor name cannot be empty."
            );
        }

        if (updatedInvoice.getAmount() == null
                || updatedInvoice.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Enter a valid invoice amount."
            );
        }

        if (updatedInvoice.getInvoiceDate() == null) {
            throw new IllegalArgumentException(
                    "Invoice date cannot be empty."
            );
        }

        // Update only human-editable fields
        invoice.setVendorName(updatedInvoice.getVendorName().trim());
        invoice.setAmount(updatedInvoice.getAmount());
        invoice.setInvoiceDate(updatedInvoice.getInvoiceDate());

        return invoiceRepository.save(invoice);
    }

    // Approve invoice
    public Invoice approveInvoice(Long id) {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invoice not found.")
                );

        if (!"PENDING_REVIEW".equals(invoice.getStatus())) {
            throw new IllegalArgumentException(
                    "Only invoices pending review can be approved."
            );
        }

        invoice.setStatus("APPROVED");

        return invoiceRepository.save(invoice);
    }

    // Reject invoice
    public Invoice rejectInvoice(Long id) {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invoice not found.")
                );

        if (!"PENDING_REVIEW".equals(invoice.getStatus())) {
            throw new IllegalArgumentException(
                    "Only invoices pending review can be rejected."
            );
        }

        invoice.setStatus("REJECTED");

        return invoiceRepository.save(invoice);
    }
}
