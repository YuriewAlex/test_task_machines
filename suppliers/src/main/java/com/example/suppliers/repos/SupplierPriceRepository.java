package com.example.suppliers.repos;

import com.example.suppliers.model.*;
import org.springframework.data.jpa.repository.*;

import java.time.LocalDate;
import java.util.*;

public interface SupplierPriceRepository extends JpaRepository<SupplierPrice, Long> {
    @Query("""
        select p from SupplierPrice p where p.supplier.id = :supplierId and p.product.id = :productId
        and p.validFrom <= :to and p.validTo >= :from""")
    List<SupplierPrice> findOverlapping(Long supplierId, Long productId, LocalDate from, LocalDate to);

    @EntityGraph(attributePaths = {"supplier", "product"})
    List<SupplierPrice> findBySupplierIdOrderByValidFromAscProductIdAsc(Long supplierId);
}
