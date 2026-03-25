package dev.kimfri.springcookbook.service;

import dev.kimfri.springcookbook.repository.ImageRepository;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class ImageService {

  private final ImageRepository imageRepository;

  public ImageService(ImageRepository imageRepository) {
    this.imageRepository = imageRepository;
  }

  public String uploadImage(MultipartFile file, String filename) throws IOException {
    return imageRepository.upload(file, filename);
  }

  public ResponseEntity<Resource> downloadImage(String fileName) throws IOException {
    final Optional<Resource> optionalResource = imageRepository.downloadImage(fileName);
    if (optionalResource.isEmpty()) {
      return ResponseEntity.notFound().build();
    }

    final Resource resource = optionalResource.get();
    String contentType = imageRepository.getContentType(fileName);
    if (contentType == null) {
      contentType = "application/octet-stream";
    }

    return ResponseEntity.ok()
        .contentType(MediaType.parseMediaType(contentType))
        .header(HttpHeaders.CONTENT_DISPOSITION,
            "attachment; filename=\"" + resource.getFilename() + "\"")
        .body(resource);
  }
}
