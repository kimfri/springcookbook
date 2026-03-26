package dev.kimfri.springcookbook.service;

import dev.kimfri.springcookbook.model.Recipe;
import dev.kimfri.springcookbook.model.RecipeDto;
import dev.kimfri.springcookbook.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Optional;

@Service
public class RecipeService {

  RecipeRepository recipeRepository;

  public RecipeService(RecipeRepository recipeRepository) {
    this.recipeRepository = recipeRepository;
  }

  public RecipeDto addRecipe(RecipeDto recipeDto) {
    final Integer maxId = recipeRepository.getRecipes().stream()
        .max(Comparator.comparing(Recipe::getId))
        .map(Recipe::getId)
        .orElse(0);

    final Recipe recipe = new Recipe(maxId + 1,
        recipeDto.name(),
        recipeDto.ingredient(),
        recipeDto.imageName());

    recipeRepository.addRecipe(recipe);
    return recipeDto;

  }

  public Optional<RecipeDto> getRecipe(Integer id) {

    final Optional<Recipe> recipeById = recipeRepository.getRecipeById(id);
    if (recipeById.isEmpty()) return Optional.empty();

    final Recipe recipe = recipeById.get();
    return Optional.of(new RecipeDto(
        recipe.getImageName(),
        recipe.getIngredient(),
        recipe.getImageName()
    ));
  }
}
