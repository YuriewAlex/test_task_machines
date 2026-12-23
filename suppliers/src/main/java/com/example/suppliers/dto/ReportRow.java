package com.example.suppliers.dto;

import com.example.suppliers.model.ProductType;
import java.math.BigDecimal;

public record ReportRow(Long supplierId, String supplierName, Long productId, String productName,
                        ProductType type, BigDecimal weightKg, BigDecimal cost) {}

