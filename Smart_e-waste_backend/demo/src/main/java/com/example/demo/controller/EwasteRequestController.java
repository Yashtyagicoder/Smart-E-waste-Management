package com.example.demo.controller;

import com.example.demo.entity.EwasteRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.EwasteRequestRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/user/requests")
@PreAuthorize("hasRole('USER')")
public class EwasteRequestController {

    private final EwasteRequestRepository requestRepository;
    private final UserRepository userRepository;

    public EwasteRequestController(EwasteRequestRepository requestRepository,
                                   UserRepository userRepository) {
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    /* ===== CREATE REQUEST ===== */
    @PostMapping
    public ResponseEntity<?> create(@RequestBody EwasteRequest req,
                                    Principal principal) {

        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow();

        req.setUser(user);
        req.setStatus(EwasteRequest.Status.PENDING);
        req.setPreferredPickupTime(LocalDateTime.now());

        return ResponseEntity.ok(requestRepository.save(req));
    }

    /* ===== VIEW OWN REQUESTS ===== */
    @GetMapping
    public List<EwasteRequest> myRequests(Principal principal) {

        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow();

        return requestRepository.findByUserId(user.getId());
    }
}
