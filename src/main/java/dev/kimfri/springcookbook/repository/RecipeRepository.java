package dev.kimfri.springcookbook.repository;

import dev.kimfri.springcookbook.model.Recipe;

import java.util.List;
import java.util.Optional;

public interface RecipeRepository {
  boolean addRecipe(Recipe recipie);
  List<Recipe> getRecipes();
  Optional<Recipe> getRecipeById(int id);
}
