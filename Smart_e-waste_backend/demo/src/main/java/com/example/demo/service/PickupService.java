package com.example.demo.service;

import com.example.demo.entity.EwasteRequest;
import com.example.demo.entity.OtpVerification;
import com.example.demo.entity.Pickup;
import com.example.demo.repository.EwasteRequestRepository;
import com.example.demo.repository.OtpRepository;
import com.example.demo.repository.PickupRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PickupService {

    private final PickupRepository pickupRepository;
    private final EwasteRequestRepository requestRepository;
    private final OtpRepository otpRepository;

    public PickupService(PickupRepository pickupRepository,
                         EwasteRequestRepository requestRepository,
                         OtpRepository otpRepository) {
        this.pickupRepository = pickupRepository;
        this.requestRepository = requestRepository;
        this.otpRepository = otpRepository;
    }

    /* ================= SCHEDULE PICKUP ================= */
    public Pickup schedulePickup(Long requestId,
                             String agentName,
                             String agentPhone,
                             LocalDateTime time) {

    EwasteRequest req = requestRepository.findById(requestId)
            .orElseThrow(() -> new RuntimeException("Request not found"));

    Pickup pickup = pickupRepository.findByRequestId(requestId)
            .orElse(new Pickup());

    pickup.setRequest(req);
    pickup.setPickupAgentName(agentName);
    pickup.setPickupAgentPhone(agentPhone);
    pickup.setScheduledTime(time);
    pickup.setStatus(Pickup.Status.SCHEDULED);

    req.setStatus(EwasteRequest.Status.SCHEDULED);
    requestRepository.save(req);

    return pickupRepository.save(pickup);
}


    /* ================= COMPLETE PICKUP (OTP REQUIRED) ================= */
    public void completePickup(Long pickupId) {

        Pickup pickup = pickupRepository.findById(pickupId)
                .orElseThrow(() -> new RuntimeException("Pickup not found"));

        OtpVerification otp = otpRepository.findByPickupId(pickupId)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (!otp.isVerified()) {
            throw new RuntimeException("OTP not verified. Cannot complete pickup.");
        }

        pickup.setStatus(Pickup.Status.COMPLETED);
        pickupRepository.save(pickup);

        EwasteRequest request = pickup.getRequest();
        request.setStatus(EwasteRequest.Status.COMPLETED);
        requestRepository.save(request);
    }
}
