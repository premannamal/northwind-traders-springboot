package com.pluralsight.workbook_9.northwind_traders_springboot.repository;

import com.pluralsight.workbook_9.northwind_traders_springboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryIgnoreCase(String category);
    List<Product> findByprice(BigDecimal price);
    List<Product> findByNameIgnoreCase(String name);

}