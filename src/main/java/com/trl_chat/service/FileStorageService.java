package com.trl_chat.service;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;
import java.util.UUID;

@Service
public class FileStorageService {

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("png", "jpg", "jpeg", "gif", "webp", "pdf");

    @PostConstruct
    public void init() throws IOException {
        Files.createDirectories(Paths.get(uploadDir).toAbsolutePath());
    }

    public String store(MultipartFile file) {
        String originalName = file.getOriginalFilename();

      
        String ext = "";
        if (originalName != null && originalName.contains(".")) {
            ext = originalName.substring(originalName.lastIndexOf('.') + 1).toLowerCase();
        }


        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            throw new RuntimeException("File type not allowed! Only: " + ALLOWED_EXTENSIONS);
        }

      
        String storedName = UUID.randomUUID() + "." + ext;

        Path target = Paths.get(uploadDir).toAbsolutePath().resolve(storedName);
        try {
            file.transferTo(target.toFile());
        } catch (IOException e) {
            throw new RuntimeException("File save failed: " + e.getMessage());
        }

        return storedName;
    }
}