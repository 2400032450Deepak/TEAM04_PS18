package com.klef.sdp.urbanglide.payment;

import com.klef.sdp.urbanglide.payment.dto.PaymentRequest;
import com.klef.sdp.urbanglide.payment.dto.PaymentResponse;
import com.klef.sdp.urbanglide.payment.entity.Payment;
import com.klef.sdp.urbanglide.payment.repository.PaymentRepository;
import com.klef.sdp.urbanglide.payment.service.PaymentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * JUnit 5 unit tests for PaymentServiceImpl.
 * No Spring context — PaymentRepository is mocked.
 */
@ExtendWith(MockitoExtension.class)
class PaymentServiceImplTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    // ── processPayment ────────────────────────────────────────────────────

    @Test
    void processPayment_savesPaymentWithSuccessStatus() {
        PaymentRequest req = new PaymentRequest(10L, BigDecimal.valueOf(99.99));

        Payment saved = buildPayment(1L, 10L, BigDecimal.valueOf(99.99), "SUCCESS");
        when(paymentRepository.save(any(Payment.class))).thenReturn(saved);

        PaymentResponse response = paymentService.processPayment(req);

        assertEquals(1L, response.getPaymentId());
        assertEquals(10L, response.getRideId());
        assertEquals(0, BigDecimal.valueOf(99.99).compareTo(response.getAmount()));
        assertEquals("SUCCESS", response.getStatus());
        verify(paymentRepository).save(any(Payment.class));
    }

    @Test
    void processPayment_statusIsAlwaysSuccess() {
        // The service always sets status = "SUCCESS" (mocked payment processing)
        PaymentRequest req = new PaymentRequest(20L, BigDecimal.valueOf(50.00));
        Payment saved = buildPayment(2L, 20L, BigDecimal.valueOf(50.00), "SUCCESS");
        when(paymentRepository.save(any(Payment.class))).thenReturn(saved);

        PaymentResponse response = paymentService.processPayment(req);

        assertEquals("SUCCESS", response.getStatus());
    }

    // ── getPaymentById ────────────────────────────────────────────────────

    @Test
    void getPaymentById_found_returnsResponse() {
        Payment payment = buildPayment(3L, 30L, BigDecimal.valueOf(75.00), "SUCCESS");
        when(paymentRepository.findById(3L)).thenReturn(Optional.of(payment));

        PaymentResponse response = paymentService.getPaymentById(3L);

        assertEquals(3L, response.getPaymentId());
        assertEquals(30L, response.getRideId());
    }

    @Test
    void getPaymentById_notFound_throwsRuntimeException() {
        when(paymentRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> paymentService.getPaymentById(99L));
        assertTrue(ex.getMessage().contains("99"));
    }

    // ── getPaymentByRideId ────────────────────────────────────────────────

    @Test
    void getPaymentByRideId_found_returnsResponse() {
        Payment payment = buildPayment(4L, 40L, BigDecimal.valueOf(120.00), "SUCCESS");
        when(paymentRepository.findByRideId(40L)).thenReturn(Optional.of(payment));

        PaymentResponse response = paymentService.getPaymentByRideId(40L);

        assertEquals(4L, response.getPaymentId());
        assertEquals(40L, response.getRideId());
    }

    @Test
    void getPaymentByRideId_notFound_throwsRuntimeException() {
        when(paymentRepository.findByRideId(999L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> paymentService.getPaymentByRideId(999L));
        assertTrue(ex.getMessage().contains("999"));
    }

    // ── helper ────────────────────────────────────────────────────────────

    private Payment buildPayment(Long id, Long rideId, BigDecimal amount, String status) {
        Payment p = new Payment();
        p.setPaymentId(id);
        p.setRideId(rideId);
        p.setAmount(amount);
        p.setStatus(status);
        return p;
    }
}
