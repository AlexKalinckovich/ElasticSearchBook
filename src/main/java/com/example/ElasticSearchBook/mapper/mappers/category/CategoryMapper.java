package com.example.ElasticSearchBook.mapper.mappers.category;

import com.example.ElasticSearchBook.mapper.dto.category.CategoryDto;
import com.example.ElasticSearchBook.model.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto.Response toResponse(final Category entity);
    Category toEntity(final CategoryDto.CreateRequest request);
}
