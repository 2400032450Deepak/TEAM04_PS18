package com.klef.sdp.urbanglide.payment.service;

import com.klef.sdp.urbanglide.payment.dto.PaymentRequest;
import com.klef.sdp.urbanglide.payment.dto.PaymentResponse;
import com.klef.sdp.urbanglide.payment.entity.Payment;
import com.klef.sdp.urbanglide.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {

        Payment payment = new Payment();

        payment.setRideId(request.getRideId());
        payment.setAmount(request.getAmount());

        // Mock payment processing for the academic project.
        payment.setStatus("SUCCESS");

        Payment savedPayment = paymentRepository.save(payment);

        return mapToResponse(savedPayment);
    }

    @Override
    public PaymentResponse getPaymentById(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found with id: " + paymentId));

        return mapToResponse(payment);
    }

    @Override
    public PaymentResponse getPaymentByRideId(Long rideId) {

        Payment payment = paymentRepository.findByRideId(rideId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found for ride id: " + rideId));

        return mapToResponse(payment);
    }

    private PaymentResponse mapToResponse(Payment payment) {

        PaymentResponse response = new PaymentResponse();

        response.setPaymentId(payment.getPaymentId());
        response.setRideId(payment.getRideId());
        response.setAmount(payment.getAmount());
        response.setStatus(payment.getStatus());

        return response;
    }
}
