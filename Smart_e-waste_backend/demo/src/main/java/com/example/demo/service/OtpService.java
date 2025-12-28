package com.example.demo.service;

import com.example.demo.entity.OtpVerification;
import com.example.demo.entity.Pickup;
import com.example.demo.repository.OtpRepository;
import com.example.demo.repository.PickupRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpService {

    private final OtpRepository otpRepository;
    private final PickupRepository pickupRepository;
    private final EmailService emailService;

    public OtpService(OtpRepository otpRepository,
                      PickupRepository pickupRepository,
                      EmailService emailService) {
        this.otpRepository = otpRepository;
        this.pickupRepository = pickupRepository;
        this.emailService = emailService;
    }

    /* ===== Generate & Email OTP ===== */
    public void generateOtp(Long pickupId) {

        Pickup pickup = pickupRepository.findById(pickupId)
                .orElseThrow(() -> new RuntimeException("Pickup not found"));

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        OtpVerification verification = new OtpVerification();
        verification.setPickup(pickup);
        verification.setOtp(otp);
        verification.setVerified(false);
        verification.setExpiryTime(LocalDateTime.now().plusMinutes(10));

        otpRepository.save(verification);

        // SEND EMAIL TO USER
        String userEmail = pickup.getRequest().getUser().getEmail();
        emailService.sendOtpEmail(userEmail, otp);
    }

    /* ===== Verify OTP ===== */
    public boolean verifyOtp(Long pickupId, String otp) {

        OtpVerification v = otpRepository.findByPickupId(pickupId)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (v.isVerified()) return false;
        if (v.getExpiryTime().isBefore(LocalDateTime.now())) return false;

        if (v.getOtp().equals(otp)) {
            v.setVerified(true);
            otpRepository.save(v);
            return true;
        }

        return false;
    }
}
