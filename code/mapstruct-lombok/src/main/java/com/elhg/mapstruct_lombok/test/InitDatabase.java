package com.elhg.mapstruct_lombok.test;


import com.elhg.mapstruct_lombok.dto.GetProduct;
import com.elhg.mapstruct_lombok.entity.Product;
import com.elhg.mapstruct_lombok.mapper.ProductMapper;
import com.elhg.mapstruct_lombok.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class InitDatabase {


    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Bean
    public CommandLineRunner testProductMapper() {
        return args -> {
            System.out.println("-- PRODUCTS & CATEGORY FROM DB,  QUERY REPOSITORY--");
            List<Product> products = productRepository.findAll();
            products.forEach(System.out::println);

            System.out.println("-- ENTITIES TO DTO  1x1 --");
            List<GetProduct> getProducts = products.stream()
                    .map(productMapper::toGetDTO)
                    .peek(System.out::println)
                    .toList();

            System.out.println("-- ENTITIES TO DTO, List --");
            List<GetProduct> getProducts2 = productMapper.toGetProductList(products);
            getProducts2.forEach(System.out::println);

            System.out.println("-- DTO TO Entities List --");
            List<Product> products2 = productMapper.toEntityList(getProducts2);
            products2.forEach(System.out::println);

        };
    }

}
