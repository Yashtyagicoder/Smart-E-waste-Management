package com.example.demo.service;

import com.example.demo.entity.EwasteRequest;
import com.example.demo.entity.RequestImage;
import com.example.demo.repository.EwasteRequestRepository;
import com.example.demo.repository.RequestImageRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class RequestImageService {

    private static final String UPLOAD_DIR = "upload";

    private final RequestImageRepository imageRepository;
    private final EwasteRequestRepository requestRepository;

    public RequestImageService(RequestImageRepository imageRepository,
                               EwasteRequestRepository requestRepository) {
        this.imageRepository = imageRepository;
        this.requestRepository = requestRepository;
    }

    /* ===== Upload Image ===== */
    public void uploadImage(Long requestId, MultipartFile file) {

        EwasteRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        try {
            Files.createDirectories(Paths.get(UPLOAD_DIR));

            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR + fileName);

            Files.write(filePath, file.getBytes());

            RequestImage image = new RequestImage();
            image.setImagePath(filePath.toString());
            image.setRequest(request);

            imageRepository.save(image);

        } catch (Exception e) {
            throw new RuntimeException("Image upload failed");
        }
    }

    /* ===== Admin View Images ===== */
    public List<RequestImage> getImagesByRequest(Long requestId) {
        return imageRepository.findByRequestId(requestId);
    }
}
