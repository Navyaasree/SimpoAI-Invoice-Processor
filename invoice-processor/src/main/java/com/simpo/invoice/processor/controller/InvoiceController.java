
package com.simpo.invoice.processor.controller;

import com.simpo.invoice.processor.entity.Invoice;
import com.simpo.invoice.processor.service.InvoiceService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpStatus;
import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = "http://localhost:4200")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    // API 1: Get all invoices
    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    // API 2: Get invoice by ID
    @GetMapping("/{id}")
    public ResponseEntity<Invoice> getInvoiceById(@PathVariable Long id) {
        return invoiceService.getInvoiceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // API 3: Create an invoice (temporary test API)
    @PostMapping("/test")
    public Invoice createTestInvoice(@RequestBody Invoice invoice) {
        return invoiceService.saveInvoice(invoice);
    }

    // API 4: Upload an invoice
    @PostMapping("/upload")
    public ResponseEntity<?> uploadInvoice(
            @RequestParam("file") MultipartFile file) {

        try {
            Invoice invoice = invoiceService.uploadInvoice(file);

            return ResponseEntity.status(HttpStatus.CREATED).body(invoice);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Unable to save invoice file."));
        }
    }

    // API 5: Update invoice details after human review
    @PutMapping("/{id}/review")
    public ResponseEntity<?> reviewInvoice(
            @PathVariable Long id,
            @RequestBody Invoice updatedInvoice) {

        try {
            Invoice invoice = invoiceService.reviewInvoice(id, updatedInvoice);
            return ResponseEntity.ok(invoice);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // API 6: Approve invoice
    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveInvoice(@PathVariable Long id) {

        try {
            Invoice invoice = invoiceService.approveInvoice(id);
            return ResponseEntity.ok(invoice);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // API 7: Reject invoice
    @PutMapping("/{id}/reject")
    public ResponseEntity<?> rejectInvoice(@PathVariable Long id) {

        try {
            Invoice invoice = invoiceService.rejectInvoice(id);
            return ResponseEntity.ok(invoice);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }
}

