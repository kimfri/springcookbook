package dev.kimfri.springcookbook.repository.impl;

import dev.kimfri.springcookbook.repository.ImageRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;

@Repository
public class ImageRepositoryImpl implements ImageRepository {

  final Path uploadDir = Paths.get("target", "uploads");

  @Override
  public String upload(MultipartFile file, String fileName) throws IOException {

    if (file.isEmpty()) {
      return "Filen är tom.";
    }

    Files.createDirectories(uploadDir);

    Path destination = uploadDir.resolve(fileName).normalize();

    // Säkerhetskontroll: förhindra path traversal
    if (!destination.startsWith(uploadDir)) {
      return "Ogiltigt filnamn.";
    }

    Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

    return "Fil sparad som: " + fileName;
  }

  @Override
  public Optional<Resource> downloadImage(String fileName) throws IOException {
    Path filePath = uploadDir.resolve(fileName).normalize();

    // Säkerhetskontroll: förhindra path traversal
    if (!filePath.startsWith(uploadDir)) {
      return Optional.empty();
    }

    Resource resource = new UrlResource(filePath.toUri());

    if (!resource.exists() || !resource.isReadable()) {
      return Optional.empty();
    }

    return Optional.of(resource);
  }

  @Override
  public String getContentType(String fileName) throws IOException {
    Path filePath = uploadDir.resolve(fileName).normalize();

    String contentType = Files.probeContentType(filePath);
    if (contentType == null) {
      contentType = "application/octet-stream";
    }
    return contentType;
  }
}
