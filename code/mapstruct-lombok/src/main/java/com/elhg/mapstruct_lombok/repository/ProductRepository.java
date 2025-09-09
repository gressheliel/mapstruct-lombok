package com.elhg.mapstruct_lombok.repository;

import com.elhg.mapstruct_lombok.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
