package com.company.controller;

import com.company.dto.CategoryDto;
import com.company.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("category")
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/create")
    public ResponseEntity<?> createCategory(@RequestBody CategoryDto dto) {

        return categoryService.createCategory(dto);
    }

    @GetMapping("/get_all")
    public ResponseEntity<?> getCategory() {

        return categoryService.getCategories();
    }
}
