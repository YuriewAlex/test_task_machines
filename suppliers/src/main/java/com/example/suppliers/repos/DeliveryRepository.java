package com.example.suppliers.repos;

import com.example.suppliers.model.*;
import org.springframework.data.jpa.repository.*;

import com.example.suppliers.dto.ReportRow;
import java.time.LocalDate;
import java.util.List;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    @Query("""
        select new com.example.suppliers.dto.ReportRow(s.id, s.name, p.id, p.name, p.type, sum(i.weightKg), sum(i.cost))
        from DeliveryItem i join i.delivery d join d.supplier s join i.product p
        where d.deliveryDate between :from and :to
        group by s.id, s.name, p.id, p.name, p.type
        order by s.id, p.id""")
    List<ReportRow> report(LocalDate from, LocalDate to);
}
