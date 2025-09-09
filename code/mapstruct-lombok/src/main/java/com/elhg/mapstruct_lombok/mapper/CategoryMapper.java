package com.elhg.mapstruct_lombok.mapper;


import com.elhg.mapstruct_lombok.dto.GetCategory;
import com.elhg.mapstruct_lombok.dto.GetProduct;
import com.elhg.mapstruct_lombok.entity.Category;
import com.elhg.mapstruct_lombok.entity.Product;
import com.elhg.mapstruct_lombok.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Objects;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class CategoryMapper {

    @Autowired
    private CategoryRepository categoryRepository;

    @Mappings({
            @Mapping(source = "id", target = "categoryId"),
            @Mapping(source = "name", target = "categoryName"),
    })
    abstract GetCategory toGetDTO(Category category);

    //@InheritInverseConfiguration
    Category toEntity(GetCategory getCategory){
        if (Objects.isNull(getCategory) ) {
            return null;
        }

        Category categoryInDB = categoryRepository.
                findById(getCategory.getCategoryId())
                .orElse(null);

        if(Objects.isNull(categoryInDB)){
            return null;
        }

        return categoryInDB;
    }


    abstract List<GetCategory> toGetCategoryList(List<Category> categoriesList);
    abstract List<Category> toEntityList(List<GetCategory> getCategoryList);

}
