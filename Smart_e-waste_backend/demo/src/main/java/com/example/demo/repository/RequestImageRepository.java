package com.example.demo.repository;

import com.example.demo.entity.RequestImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestImageRepository extends JpaRepository<RequestImage, Long> {
    List<RequestImage> findByRequestId(Long requestId);
}
