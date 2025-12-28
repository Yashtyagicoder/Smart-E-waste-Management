package com.example.demo.controller;

import com.example.demo.dto.OtpRequest;
import com.example.demo.service.OtpService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pickup")
@PreAuthorize("hasRole('PICKUP')")
@CrossOrigin("*")
public class OtpController {

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    /* ================= VERIFY OTP ================= */
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpRequest request) {

        boolean verified = otpService.verifyOtp(
                request.getPickupId(),
                request.getOtp()
        );

        if (!verified) {
            return ResponseEntity.badRequest()
                    .body("Invalid or expired OTP");
        }

        return ResponseEntity.ok("OTP verified successfully");
    }
}
