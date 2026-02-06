package com.tsmecom.demo.Mapper;

import com.tsmecom.demo.Dto.CategoryRequestDto;
import com.tsmecom.demo.Dto.CategoryResponseDto;
import com.tsmecom.demo.Entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    public Category toEntity(CategoryRequestDto dto){
        Category category = new Category();
        category.setName(dto.getName());
        return category;
    }
    public CategoryResponseDto toDto(Category entity){
        CategoryResponseDto dto = new CategoryResponseDto();
        dto.setCategoryId(entity.getCategoryId());
        dto.setName(entity.getName());
        return dto;
    }
}
