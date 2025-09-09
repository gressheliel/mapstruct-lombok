package com.elhg.mapstruct_lombok.repository;

import com.elhg.mapstruct_lombok.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
