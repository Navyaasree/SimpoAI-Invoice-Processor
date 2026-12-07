
package com.simpo.invoice.processor.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public String getStoredFilePath() {
    return storedFilePath;
}

public void setStoredFilePath(String storedFilePath) {
    this.storedFilePath = storedFilePath;
}

    private String originalFileName;
    private String storedFilePath;

    private String vendorName;

    private BigDecimal amount;

    private LocalDate invoiceDate;

    private BigDecimal vendorConfidence;

    private BigDecimal amountConfidence;

    private BigDecimal dateConfidence;

    private String status = "PROCESSING";

    private LocalDateTime createdAt = LocalDateTime.now();

    public Invoice() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public BigDecimal getVendorConfidence() {
        return vendorConfidence;
    }

    public void setVendorConfidence(BigDecimal vendorConfidence) {
        this.vendorConfidence = vendorConfidence;
    }

    public BigDecimal getAmountConfidence() {
        return amountConfidence;
    }

    public void setAmountConfidence(BigDecimal amountConfidence) {
        this.amountConfidence = amountConfidence;
    }

    public BigDecimal getDateConfidence() {
        return dateConfidence;
    }

    public void setDateConfidence(BigDecimal dateConfidence) {
        this.dateConfidence = dateConfidence;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

