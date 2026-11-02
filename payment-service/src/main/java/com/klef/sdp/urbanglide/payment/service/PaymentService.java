package com.klef.sdp.urbanglide.payment.service;

import com.klef.sdp.urbanglide.payment.dto.PaymentRequest;
import com.klef.sdp.urbanglide.payment.dto.PaymentResponse;

public interface PaymentService {

    PaymentResponse processPayment(PaymentRequest request);

    PaymentResponse getPaymentById(Long paymentId);

    PaymentResponse getPaymentByRideId(Long rideId);
}
