package com.example.suppliers.service;

import com.example.suppliers.dto.Dtos.*;
import com.example.suppliers.model.*;
import com.example.suppliers.repos.*;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class PriceService {
    private final SupplierPriceRepository prices;
    private final SupplierRepository suppliers;
    private final ProductRepository products;

    public PriceService(SupplierPriceRepository prices, SupplierRepository suppliers, ProductRepository products) {
        this.prices = prices; this.suppliers = suppliers; this.products = products;
    }

    public PriceResponse create(PriceRequest r) {
        if (r.validTo().isBefore(r.validFrom()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Неверно указан период");
        var supplier = suppliers.findById(r.supplierId()).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Поставщик не найден"));
        var product = products.findById(r.productId()).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Продукция не найдена"));
        if (!prices.findOverlapping(r.supplierId(), r.productId(), r.validFrom(), r.validTo()).isEmpty())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Период пересекается с существующей ценой");
        return toResponse(prices.save(new SupplierPrice(supplier, product, r.validFrom(), r.validTo(), r.pricePerKg())));
    }

    @Transactional(readOnly = true)
    public List<PriceResponse> list(Long supplierId) {
        return prices.findBySupplierIdOrderByValidFromAscProductIdAsc(supplierId).stream().map(this::toResponse).toList();
    }

    private PriceResponse toResponse(SupplierPrice p) {
        return new PriceResponse(p.getId(), p.getSupplier().getId(), p.getProduct().getId(),
                p.getProduct().getName(), p.getValidFrom(), p.getValidTo(), p.getPricePerKg());
    }
}
