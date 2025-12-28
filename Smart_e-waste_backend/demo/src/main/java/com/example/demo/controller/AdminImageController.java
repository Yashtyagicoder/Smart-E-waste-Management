package com.example.demo.controller;

import com.example.demo.entity.RequestImage;
import com.example.demo.repository.RequestImageRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/images")
@CrossOrigin
public class AdminImageController {

    private final RequestImageRepository imageRepository;

    public AdminImageController(RequestImageRepository imageRepository) {
        this.imageRepository = imageRepository;
    }

    @GetMapping("/{requestId}")
    public List<RequestImage> getImages(@PathVariable Long requestId) {
        return imageRepository.findByRequestId(requestId);
    }
}
