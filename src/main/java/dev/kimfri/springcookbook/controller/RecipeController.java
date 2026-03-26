package dev.kimfri.springcookbook.controller;

import dev.kimfri.springcookbook.model.RecipeDto;
import dev.kimfri.springcookbook.service.RecipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/cookbook/")
public class RecipeController {

  private final RecipeService recipeService;

  public RecipeController(RecipeService recipeService) {
    this.recipeService = recipeService;
  }

  @PostMapping("/recipes")
  public ResponseEntity<String> createRecipe(@RequestBody RecipeDto recipeDto) {

    final RecipeDto addedRecipe = recipeService.addRecipe(recipeDto);

    return ResponseEntity.ok("Recept skapat: " + addedRecipe.name());
  }

  @GetMapping("/recipes/{id}")
  public ResponseEntity<RecipeDto> getRecipe(@PathVariable int id) {


    final Optional<RecipeDto> recipeDto = recipeService.getRecipe(id);
    return recipeDto.map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }
}
