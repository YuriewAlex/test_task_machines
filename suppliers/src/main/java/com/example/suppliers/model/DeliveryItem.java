package com.example.suppliers.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
public class DeliveryItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY) private Delivery delivery;
    @ManyToOne(optional = false, fetch = FetchType.LAZY) private Product product;
    @Column(nullable = false, precision = 12, scale = 3) private BigDecimal weightKg;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal pricePerKg;
    @Column(nullable = false, precision = 16, scale = 2) private BigDecimal cost;

    protected DeliveryItem() {}
    DeliveryItem(Delivery delivery, Product product, BigDecimal weight, BigDecimal price) {
        this.delivery = delivery; this.product = product;
        this.weightKg = weight; this.pricePerKg = price;
        this.cost = weight.multiply(price).setScale(2, RoundingMode.HALF_UP);
    }
    public Product getProduct() { return product; }
    public BigDecimal getWeightKg() { return weightKg; }
    public BigDecimal getPricePerKg() { return pricePerKg; }
    public BigDecimal getCost() { return cost; }
}
