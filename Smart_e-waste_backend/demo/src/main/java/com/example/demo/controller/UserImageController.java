package com.example.demo.controller;

import com.example.demo.service.RequestImageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/user/images")
@CrossOrigin
public class UserImageController {

    private final RequestImageService imageService;

    public UserImageController(RequestImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping("/upload/{requestId}")
    public ResponseEntity<?> upload(
            @PathVariable Long requestId,
            @RequestParam("file") MultipartFile file) throws Exception {

        imageService.uploadImage(requestId, file);
        return ResponseEntity.ok("Image uploaded");
    }
}
