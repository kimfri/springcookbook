package dev.kimfri.springcookbook.model;

public class Recipe {

  private int id;
  private String name;
  private String ingredient;
  private String imageName;

  public Recipe(int id, String name, String ingredient, String imageName) {
    this.id = id;
    this.name = name;
    this.ingredient = ingredient;
    this.imageName = imageName;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getIngredient() {
    return ingredient;
  }

  public void setIngredient(String ingredient) {
    this.ingredient = ingredient;
  }

  public String getImageName() {
    return imageName;
  }

  public void setImageName(String imageName) {
    this.imageName = imageName;
  }

  @Override
  public String toString() {
    return "Recipe{" +
        "id=" + id +
        ", name='" + name + '\'' +
        ", ingredient='" + ingredient + '\'' +
        ", imageName='" + imageName + '\'' +
        '}';
  }
}
