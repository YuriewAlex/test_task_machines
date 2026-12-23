package com.example.suppliers.web;

import com.example.suppliers.dto.Dtos.*;
import com.example.suppliers.model.*;
import com.example.suppliers.repos.*;
import com.example.suppliers.service.*;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final SupplierRepository suppliers;
    private final ProductRepository products;
    private final PriceService prices;
    private final DeliveryService deliveries;
    private final ReportService reports;

    public ApiController(SupplierRepository suppliers, ProductRepository products, PriceService prices,
                         DeliveryService deliveries, ReportService reports) {
        this.suppliers = suppliers; this.products = products; this.prices = prices;
        this.deliveries = deliveries; this.reports = reports;
    }

    @GetMapping("/suppliers")
    public List<Supplier> suppliers() { return suppliers.findAll(Sort.by("id")); }

    @GetMapping("/products")
    public List<Product> products() { return products.findAll(Sort.by("id")); }

    @GetMapping("/prices")
    public List<PriceResponse> prices(@RequestParam Long supplierId) { return prices.list(supplierId); }

    @PostMapping("/prices")
    @ResponseStatus(HttpStatus.CREATED)
    public PriceResponse addPrice(@Valid @RequestBody PriceRequest request) { return prices.create(request); }

    @PostMapping("/deliveries")
    @ResponseStatus(HttpStatus.CREATED)
    public DeliveryResponse accept(@Valid @RequestBody DeliveryRequest request) { return deliveries.accept(request); }

    @GetMapping("/reports/deliveries")
    public Report report(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return reports.build(from, to);
    }
}
