package com.pm.springstream.repository;

import com.pm.springstream.model.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<InvoiceItem, Long> {
}
