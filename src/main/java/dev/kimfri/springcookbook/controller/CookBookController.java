package dev.kimfri.springcookbook.controller;

import dev.kimfri.springcookbook.model.CookBook;
import dev.kimfri.springcookbook.service.CookBookService;
import dev.kimfri.springcookbook.service.ImageService;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("cookbook")
public class CookBookController {

  private final CookBookService cookBookService;
  private final ImageService imageService;

  public CookBookController(CookBookService cookBookService,
                            ImageService imageService) {
    this.cookBookService = cookBookService;
    this.imageService = imageService;
  }

  @GetMapping("book")
  public ResponseEntity<String> getCookBook() {

    final Optional<CookBook> cookBookById = cookBookService.findById(1);
    return cookBookById.map(cookBook ->
            ResponseEntity.ok(cookBook.getName()))
        .orElseGet(() -> ResponseEntity.ok("Hello World"));
  }

  @PostMapping("/upload")
  public ResponseEntity<String> uploadFile(
      @RequestParam("file") MultipartFile file,
      @RequestParam("filename") String filename) {

    try {
      return ResponseEntity.ok(imageService.uploadImage(file, filename));

    } catch (IOException e) {
      return ResponseEntity.internalServerError()
          .body("Kunde inte spara filen: " + e.getMessage());
    }
  }

  @GetMapping("/download/{filename}")
  public ResponseEntity<Resource> downloadFile(@PathVariable String filename) {
    try {
      return imageService.downloadImage(filename);
    } catch (IOException e) {
      return ResponseEntity.internalServerError().build();
    }
  }
}
