package dev.kimfri.springcookbook.repository;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

public interface ImageRepository {

  String upload(MultipartFile file, String fileName) throws IOException;

  Optional<Resource> downloadImage(String fileName) throws IOException;

  String getContentType(String fileName) throws IOException;
}
