package dev.kimfri.springcookbook.model;

public class CookBook {
  final long id;
  final String name;

  public CookBook(long id, String name) {
    this.id = id;
    this.name = name;
  }

  public long getId() {
    return id;
  }

  public String getName() {
    return name;
  }
}
