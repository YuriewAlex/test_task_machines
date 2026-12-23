package com.example.suppliers.repos;

import com.example.suppliers.model.*;
import org.springframework.data.jpa.repository.*;

public interface ProductRepository extends JpaRepository<Product, Long> {}
