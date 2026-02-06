package com.tsmecom.demo.Controller;

import com.tsmecom.demo.Dto.CategoryRequestDto;
import com.tsmecom.demo.Dto.CategoryResponseDto;
import com.tsmecom.demo.Service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    @PostMapping
    public CategoryResponseDto create(@RequestBody CategoryRequestDto dto){
        return categoryService.create(dto);
    }
    @GetMapping
    public List<CategoryResponseDto> getAll(){
        return categoryService.getAll();
    }
}
