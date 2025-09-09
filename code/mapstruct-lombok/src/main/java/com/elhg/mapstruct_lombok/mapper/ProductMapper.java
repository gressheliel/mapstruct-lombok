package com.elhg.mapstruct_lombok.mapper;


import com.elhg.mapstruct_lombok.dto.GetProduct;
import com.elhg.mapstruct_lombok.entity.Product;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {CategoryMapper.class})
public interface ProductMapper {

    @Mappings({
            @Mapping(source = "id", target = "productId"),
            @Mapping(source = "name", target = "productName"),
            @Mapping(source = "category", target = "productCategory"),
            //@Mapping(source = "category.id", target = "productCategory.categoryId"),  // En caso de no usar : uses = {CategoryMapper.class}
            //@Mapping(source = "category.name", target = "productCategory.categoryName"), // En caso de no usar : uses = {CategoryMapper.class}
            //@Mapping(source = "category.status", target = "productCategory.categoryStatus"), // En caso de no usar : uses = {CategoryMapper.class}
            @Mapping(source = "price", target = "price", numberFormat = "$#0.00"),
            @Mapping(source = "creationDate", target = "creationDate", dateFormat = "dd/MM/yyyy HH:mm:ss")
    })
    GetProduct toGetDTO(Product product);

    @InheritInverseConfiguration
    //@Mappings({@Mapping(target = "creationDate", ignore = true)})   //Ignorar campos
    Product toEntity(GetProduct getProduct);


    List<GetProduct> toGetProductList(List<Product> productsList);

    List<Product> toEntityList(List<GetProduct> getProductsList);

}
