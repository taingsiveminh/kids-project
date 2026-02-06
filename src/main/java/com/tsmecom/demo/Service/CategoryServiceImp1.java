package com.tsmecom.demo.Service;

import com.tsmecom.demo.Dto.CategoryRequestDto;
import com.tsmecom.demo.Dto.CategoryResponseDto;
import com.tsmecom.demo.Entity.Category;
import com.tsmecom.demo.Mapper.CategoryMapper;
import com.tsmecom.demo.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImp1 implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    @Override
    public CategoryResponseDto create(CategoryRequestDto dto){
        Category category = categoryMapper.toEntity(dto);
        Category saved = categoryRepository.save(category);
        return categoryMapper.toDto(saved);
    }
    @Override
    public List<CategoryResponseDto> getAll(){
        return categoryRepository.findAll();
                .stream()
                .map(categoryMapper::toDto)
                .collect(Collectors.toList());
    }
}

