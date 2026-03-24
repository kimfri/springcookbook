package dev.kimfri.springcookbook.service;

import dev.kimfri.springcookbook.model.CookBook;
import dev.kimfri.springcookbook.repository.CookBookRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CookBookService {
  private final CookBookRepository cookBookRepository;
  public CookBookService(CookBookRepository cookBookRepository) {
    this.cookBookRepository = cookBookRepository;
  }

  public Optional<CookBook> findById(long id) {
    return cookBookRepository.findById(id);
  }
}
