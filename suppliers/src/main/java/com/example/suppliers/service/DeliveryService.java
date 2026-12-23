package com.example.suppliers.service;

import com.example.suppliers.dto.Dtos.*;
import com.example.suppliers.model.*;
import com.example.suppliers.repos.*;
import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DeliveryService {
    private final DeliveryRepository deliveries;
    private final SupplierPriceRepository prices;
    private final SupplierRepository suppliers;

    public DeliveryService(DeliveryRepository deliveries, SupplierPriceRepository prices, SupplierRepository suppliers) {
        this.deliveries = deliveries; this.prices = prices; this.suppliers = suppliers;
    }

    @Transactional
    public DeliveryResponse accept(DeliveryRequest r) {
        var supplier = suppliers.findById(r.supplierId()).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Поставщик не найден"));
        var delivery = new Delivery(supplier, r.deliveryDate());
        for (var item : r.items()) {
            var price = prices.findOverlapping(r.supplierId(), item.productId(), r.deliveryDate(), r.deliveryDate())
                    .stream().findFirst().orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.UNPROCESSABLE_ENTITY, "Нет цены на продукцию для указанной даты " + item.productId()));
            delivery.addItem(price.getProduct(), item.weightKg(), price.getPricePerKg());
        }
        deliveries.save(delivery);
        var items = delivery.getItems().stream().map(i -> new ItemResponse(i.getProduct().getId(),
                i.getProduct().getName(), i.getWeightKg(), i.getPricePerKg(), i.getCost())).toList();
        return new DeliveryResponse(delivery.getId(), supplier.getId(), delivery.getDeliveryDate(), items,
                items.stream().map(ItemResponse::weightKg).reduce(BigDecimal.ZERO, BigDecimal::add),
                items.stream().map(ItemResponse::cost).reduce(BigDecimal.ZERO, BigDecimal::add));
    }
}
