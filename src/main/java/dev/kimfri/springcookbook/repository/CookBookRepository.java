package dev.kimfri.springcookbook.repository;

import dev.kimfri.springcookbook.model.CookBook;

import java.util.Optional;

public interface CookBookRepository {
  Optional<CookBook> findById(long id);
}
