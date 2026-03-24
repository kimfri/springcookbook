package dev.kimfri.springcookbook.repository.impl;

import dev.kimfri.springcookbook.model.CookBook;
import dev.kimfri.springcookbook.repository.CookBookRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class CookBookRepositoryImpl implements CookBookRepository {

  private final Map<Long, CookBook> cookBookMap = new HashMap<>();

  public CookBookRepositoryImpl() {
    cookBookMap.put(1L, new CookBook(1, "First Book"));
    cookBookMap.put(2L, new CookBook(2, "Second Book"));
  }

  @Override
  public Optional<CookBook> findById(long id) {
    return Optional.ofNullable(cookBookMap.get(id));
  }
}
