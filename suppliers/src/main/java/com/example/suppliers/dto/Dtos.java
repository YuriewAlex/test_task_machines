package com.example.suppliers.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public final class Dtos {
    public record PriceRequest(@NotNull Long supplierId, @NotNull Long productId,
                               @NotNull LocalDate validFrom, @NotNull LocalDate validTo,
                               @NotNull @Positive @Digits(integer = 10, fraction = 2) BigDecimal pricePerKg) {}
    public record PriceResponse(Long id, Long supplierId, Long productId, String productName,
                                LocalDate validFrom, LocalDate validTo, BigDecimal pricePerKg) {}

    public record DeliveryRequest(@NotNull Long supplierId, @NotNull LocalDate deliveryDate,
                                  @NotEmpty List<@NotNull @Valid ItemRequest> items) {}
    public record ItemRequest(@NotNull Long productId,
                              @NotNull @Positive @Digits(integer = 9, fraction = 3) BigDecimal weightKg) {}
    public record ItemResponse(Long productId, String productName, BigDecimal weightKg,
                               BigDecimal pricePerKg, BigDecimal cost) {}
    public record DeliveryResponse(Long id, Long supplierId, LocalDate deliveryDate,
                                   List<ItemResponse> items, BigDecimal totalWeightKg, BigDecimal totalCost) {}

    public record SupplierReport(Long supplierId, String supplierName, List<ReportRow> products,
                                 BigDecimal totalWeightKg, BigDecimal totalCost) {}
    public record Report(LocalDate from, LocalDate to, List<SupplierReport> suppliers,
                         BigDecimal totalWeightKg, BigDecimal totalCost) {}
}
