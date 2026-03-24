package dev.kimfri.springcookbook.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class ImageService {

  public String uploadImage(MultipartFile file, String filename) throws IOException {

    final Path uploadDir = Paths.get("target", "uploads");
    if (file.isEmpty()) {
      return "Filen är tom.";
    }

    Files.createDirectories(uploadDir);

    Path destination = uploadDir.resolve(filename).normalize();

    // Säkerhetskontroll: förhindra path traversal
    if (!destination.startsWith(uploadDir)) {
      return "Ogiltigt filnamn.";
    }

    Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

    return "Fil sparad som: " + filename;
  }
}
