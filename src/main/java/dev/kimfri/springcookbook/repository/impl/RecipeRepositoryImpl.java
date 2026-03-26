package dev.kimfri.springcookbook.repository.impl;

import dev.kimfri.springcookbook.model.Recipe;
import dev.kimfri.springcookbook.repository.RecipeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RecipeRepositoryImpl implements RecipeRepository {

  private static final Logger log = LoggerFactory.getLogger(RecipeRepositoryImpl.class);
  private final List<Recipe> Recipes = new ArrayList<>();

  @Override
  public boolean addRecipe(Recipe Recipe) {
    log.error("Har lagrat: {}", Recipe);
    return Recipes.add(Recipe);
  }

  @Override
  public List<Recipe> getRecipes() {
    return List.copyOf(Recipes);
  }

  @Override
  public Optional<Recipe> getRecipeById(int id) {
    return Recipes.stream()
        .filter(Recipe -> Recipe.getId() == id)
        .findFirst();
  }
}
