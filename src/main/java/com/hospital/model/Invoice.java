package com.hospital.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Invoice{

    private int invoiceId;
    private int patientId;
    private Integer admissionId;
    private Timestamp invoiceDate;
    private BigDecimal totalAmount;
    private BigDecimal discount;
    private BigDecimal taxAmount;
    private BigDecimal netAmount;
    private String status;

    public Invoice() {
    }

    public Invoice(
            int invoiceId,
            int patientId,
            Integer admissionId,
            Timestamp invoiceDate,
            BigDecimal totalAmount,
            BigDecimal discount,
            BigDecimal taxAmount,
            BigDecimal netAmount,
            String status
    ) {
        this.invoiceId = invoiceId;
        this.patientId = patientId;
        this.admissionId = admissionId;
        this.invoiceDate = invoiceDate;
        this.totalAmount = totalAmount;
        this.discount = discount;
        this.taxAmount = taxAmount;
        this.netAmount = netAmount;
        this.status = status;
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public Integer getAdmissionId() {
        return admissionId;
    }

    public void setAdmissionId(Integer admissionId) {
        this.admissionId = admissionId;
    }

    public Timestamp getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Timestamp invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}