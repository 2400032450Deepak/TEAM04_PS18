package com.urbanglide.payment.service;

import com.urbanglide.payment.dto.PaymentRequest;
import com.urbanglide.payment.dto.PaymentResponse;

public interface PaymentService {

    PaymentResponse processPayment(PaymentRequest request);

    PaymentResponse getPaymentById(Long paymentId);

    PaymentResponse getPaymentByRideId(Long rideId);
}
