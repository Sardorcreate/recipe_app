package com.company.service;

import com.company.dto.CategoryDto;
import com.company.entity.Category;
import com.company.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public ResponseEntity<?> createCategory(CategoryDto dto) {

        Optional<Category> byTitle = categoryRepository.findByTitle(dto.getTitle());

        if (byTitle.isPresent()) {
            return ResponseEntity.badRequest().body("Category already exists");
        }

        Category cat = new Category();
        cat.setTitle(dto.getTitle());
        cat.setImage(dto.getImage());
        cat.setMain(dto.isMain());

        Category save = categoryRepository.save(cat);

        CategoryDto newDto = new CategoryDto();
        newDto.setId(save.getId());
        newDto.setTitle(save.getTitle());
        newDto.setImage(save.getImage());
        newDto.setMain(save.isMain());

        return ResponseEntity.ok(newDto);
    }

    public ResponseEntity<?> getCategories() {

        List<Category> categories = (List<Category>) categoryRepository.findAll();
        List<CategoryDto> dtos = new ArrayList<>();

        if (categories.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        for (Category category : categories) {

            CategoryDto newDto = new CategoryDto();
            newDto.setId(category.getId());
            newDto.setTitle(category.getTitle());
            newDto.setImage(category.getImage());
            newDto.setMain(category.isMain());

            dtos.add(newDto);
        }

        return ResponseEntity.ok(dtos);
    }

    public Category getCategoryById(int id) {

        Optional<Category> byId = categoryRepository.findById(id);

        if (byId.isEmpty()) {
            throw new RuntimeException("Category not found");
        }

        return byId.get();
    }
}
