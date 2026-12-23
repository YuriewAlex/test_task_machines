package com.example.suppliers.service;

import com.example.suppliers.dto.*;
import com.example.suppliers.dto.Dtos.*;
import com.example.suppliers.repos.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ReportService {
    private final DeliveryRepository deliveries;

    public ReportService(DeliveryRepository deliveries) { this.deliveries = deliveries; }

    @Transactional(readOnly = true)
    public Report build(LocalDate from, LocalDate to) {
        if (to.isBefore(from))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Неверно указан период");
        var rows = deliveries.report(from, to);
        var bySupplier = rows.stream().collect(
                Collectors.groupingBy(ReportRow::supplierId, LinkedHashMap::new, Collectors.toList()));
        var result = bySupplier.values().stream().map(list -> new SupplierReport(
                list.get(0).supplierId(), list.get(0).supplierName(), list,
                sum(list, ReportRow::weightKg), sum(list, ReportRow::cost))).toList();
        return new Report(from, to, result, sum(rows, ReportRow::weightKg), sum(rows, ReportRow::cost));
    }

    private BigDecimal sum(List<ReportRow> rows, Function<ReportRow, BigDecimal> field) {
        return rows.stream().map(field).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

