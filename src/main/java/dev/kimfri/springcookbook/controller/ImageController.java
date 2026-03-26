package dev.kimfri.springcookbook.controller;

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

@CrossOrigin
@RestController
@RequestMapping("cookbook/images")
public class ImageController {

  ImageService imageService;

  public ImageController(ImageService imageService) {
    this.imageService = imageService;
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
