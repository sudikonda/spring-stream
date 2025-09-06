package com.pm.springstream.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "retail_transactions")
@Data
public class InvoiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String invoiceNo;
    private String stockCode;
    private String description;
    private Integer quantity;
    private LocalDateTime invoiceDate;
    private Double unitPrice;
    private Long customerId;
    private String country;
}
