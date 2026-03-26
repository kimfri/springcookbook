package dev.kimfri.springcookbook.controller;

import dev.kimfri.springcookbook.model.CookBook;
import dev.kimfri.springcookbook.service.CookBookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("cookbook")
public class CookBookController {

  private final CookBookService cookBookService;

  public CookBookController(CookBookService cookBookService) {
    this.cookBookService = cookBookService;
  }

  @GetMapping("book")
  public ResponseEntity<String> getCookBook() {

    final Optional<CookBook> cookBookById = cookBookService.findById(1);
    return cookBookById.map(cookBook ->
            ResponseEntity.ok(cookBook.getName()))
        .orElseGet(() -> ResponseEntity.ok("Hello World"));
  }
}
