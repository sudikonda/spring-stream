package com.pm.springstream.controller;

import com.pm.springstream.model.InvoiceItem;
import com.pm.springstream.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class InvoiceController {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @GetMapping("/invoices")
    public List<InvoiceItem> getAllInvoices() {
        return invoiceRepository.findAll();
    }
}
