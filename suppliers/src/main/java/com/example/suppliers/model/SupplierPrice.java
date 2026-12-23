package com.example.suppliers.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class SupplierPrice {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY) private Supplier supplier;
    @ManyToOne(optional = false, fetch = FetchType.LAZY) private Product product;
    @Column(nullable = false) private LocalDate validFrom;
    @Column(nullable = false) private LocalDate validTo;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal pricePerKg;

    protected SupplierPrice() {}
    public SupplierPrice(Supplier supplier, Product product, LocalDate from, LocalDate to, BigDecimal price) {
        this.supplier = supplier; this.product = product;
        this.validFrom = from; this.validTo = to; this.pricePerKg = price;
    }
    public Long getId() { return id; }
    public Supplier getSupplier() { return supplier; }
    public Product getProduct() { return product; }
    public LocalDate getValidFrom() { return validFrom; }
    public LocalDate getValidTo() { return validTo; }
    public BigDecimal getPricePerKg() { return pricePerKg; }
}
