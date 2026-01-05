package com.company.controller;

import com.company.dto.RecipeDto;
import com.company.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/recipe")
public class RecipeController {

    private final RecipeService recipeService;

    @PostMapping("/create")
    public ResponseEntity<?> createRecipe(@RequestBody RecipeDto dto) {

        return recipeService.createRecipe(dto);
    }

    @GetMapping("/get_by_category/{categoryId}")
    public ResponseEntity<?> getRecipeByCategory(@PathVariable int categoryId) {

        return recipeService.getRecipesByCategory(categoryId);
    }

    @GetMapping("/get_all")
    public ResponseEntity<?> getAllRecipes() {

        return recipeService.getAllRecipes();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getRecipe(@PathVariable int id) {

        return recipeService.getRecipe(id);
    }

}
