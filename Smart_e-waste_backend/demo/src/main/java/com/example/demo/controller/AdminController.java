package com.example.demo.controller;

import com.example.demo.entity.EwasteRequest;
import com.example.demo.entity.Pickup;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.EwasteRequestRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.OtpService;
import com.example.demo.service.PickupService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin
public class AdminController {

    private final EwasteRequestRepository requestRepository;
    private final PickupService pickupService;
    private final OtpService otpService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(EwasteRequestRepository requestRepository,
                           PickupService pickupService,
                           OtpService otpService,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.requestRepository = requestRepository;
        this.pickupService = pickupService;
        this.otpService = otpService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /* ================= CREATE PICKUP USER ================= */
    @PostMapping("/create-pickup")
    public ResponseEntity<?> createPickupUser(@RequestBody User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.PICKUP);

        userRepository.save(user);
        return ResponseEntity.ok("Pickup user created successfully");
    }

    /* ================= VIEW ALL REQUESTS ================= */
    @GetMapping("/requests")
    public List<EwasteRequest> allRequests() {
        return requestRepository.findAll();
    }

    /* ================= ACCEPT REQUEST ================= */
    @PutMapping("/requests/{id}/accept")
    public ResponseEntity<?> acceptRequest(@PathVariable Long id) {

        EwasteRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        request.setStatus(EwasteRequest.Status.ACCEPTED);
        return ResponseEntity.ok(requestRepository.save(request));
    }
    /* ================= REJECT REQUEST ================= */
    @PutMapping("/requests/{id}/reject")
public ResponseEntity<?> reject(@PathVariable Long id) {

    EwasteRequest request = requestRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Request not found"));

    request.setStatus(EwasteRequest.Status.REJECTED);

    requestRepository.save(request);

    return ResponseEntity.ok("Request rejected successfully");
}


    /* ================= SCHEDULE PICKUP + OTP ================= */
    @PostMapping("/requests/{id}/schedule")
    public ResponseEntity<?> schedulePickup(
            @PathVariable Long id,
            @RequestParam String agentName,
            @RequestParam String phone,
            @RequestParam String time) {

        Pickup pickup = pickupService.schedulePickup(
                id,
                agentName,
                phone,
                LocalDateTime.parse(time)
        );

        otpService.generateOtp(pickup.getId());

        return ResponseEntity.ok("Pickup scheduled & OTP sent");
    }
    @PutMapping("/pickup/{pickupId}/complete")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<?> completePickup(@PathVariable Long pickupId) {

    pickupService.completePickup(pickupId);

    return ResponseEntity.ok("Pickup completed successfully");
}


}