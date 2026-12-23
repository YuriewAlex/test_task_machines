package com.example.suppliers.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
public class Delivery {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY) private Supplier supplier;
    @Column(nullable = false) private LocalDate deliveryDate;
    @OneToMany(mappedBy = "delivery", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DeliveryItem> items = new ArrayList<>();

    protected Delivery() {}
    public Delivery(Supplier supplier, LocalDate date) { this.supplier = supplier; this.deliveryDate = date; }
    public void addItem(Product product, BigDecimal weight, BigDecimal price) {
        items.add(new DeliveryItem(this, product, weight, price));
    }
    public Long getId() { return id; }
    public Supplier getSupplier() { return supplier; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public List<DeliveryItem> getItems() { return items; }
}
