package com.company.repository;

import com.company.entity.Category;
import com.company.entity.Recipe;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeRepository extends CrudRepository<Recipe, Integer> {

    Optional<Recipe> findByTitle(String title);


    List<Recipe> getAllByCategoryId(Category categoryId);
}
