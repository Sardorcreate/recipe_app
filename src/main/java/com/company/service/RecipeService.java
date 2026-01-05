package com.company.service;

import com.company.dto.RecipeDto;
import com.company.entity.Category;
import com.company.entity.Recipe;
import com.company.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final CategoryService categoryService;

    public ResponseEntity<?> createRecipe(RecipeDto dto) {


        Optional<Recipe> byTitle = recipeRepository.findByTitle(dto.getTitle());

        if (byTitle.isPresent()) {
            return ResponseEntity.badRequest().body("This recipe already exists");
        }

        Category categoryById = categoryService.getCategoryById(dto.getCategoryId());

        Recipe recipe = new Recipe();
        recipe.setTitle(dto.getTitle());
        recipe.setCategoryId(categoryById);
        recipe.setDescription(dto.getDescription());
        recipe.setPhoto(dto.getPhoto());
        recipe.setTimeRequired(dto.getTimeRequired());
        recipe.setRating(dto.getRating());

        Recipe save = recipeRepository.save(recipe);

        RecipeDto newDto = entityToDto(save, categoryById.getId());

        return ResponseEntity.ok(newDto);
    }

    public ResponseEntity<?> getRecipesByCategory(int categoryId) {

        List<RecipeDto> dtos = new ArrayList<>();

        Category categoryById = categoryService.getCategoryById(categoryId);

        List<Recipe> byCategory = recipeRepository.getAllByCategoryId(categoryById);

        if (byCategory.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        for (Recipe recipe : byCategory) {

            RecipeDto newDto = entityToDto(recipe, categoryById.getId());

            dtos.add(newDto);
        }

        return ResponseEntity.ok(dtos);
    }

    public ResponseEntity<?> getAllRecipes() {

        List<RecipeDto> dtos = new ArrayList<>();
        List <Recipe> recipes = (List<Recipe>) recipeRepository.findAll();

        if (recipes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        for (Recipe recipe : recipes) {
            RecipeDto dto = entityToDto(recipe, recipe.getCategoryId().getId());

            dtos.add(dto);
        }

        return ResponseEntity.ok(dtos);
    }

    public ResponseEntity<?> getRecipe(int id) {

        Optional<Recipe> byId = recipeRepository.findById(id);

        if (byId.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        RecipeDto dto = entityToDto(byId.get(), byId.get().getCategoryId().getId());

        return ResponseEntity.ok(dto);
    }

    protected RecipeDto entityToDto(Recipe entity, int id) {

        RecipeDto newDto = new RecipeDto();
        newDto.setId(entity.getId());
        newDto.setCategoryId(id);
        newDto.setTitle(entity.getTitle());
        newDto.setDescription(entity.getDescription());
        newDto.setPhoto(entity.getPhoto());
        newDto.setTimeRequired(entity.getTimeRequired());
        newDto.setRating(entity.getRating());

        return newDto;
    }
}
