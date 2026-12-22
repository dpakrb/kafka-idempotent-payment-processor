package com.deepak.payments;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void duplicatePaymentIsIgnored() {
        PaymentEvent event = new PaymentEvent("pay-1", "acct-1", new BigDecimal("100.00"), "USD");
        when(paymentRepository.existsById("pay-1")).thenReturn(true);

        boolean processed = paymentService.process(event);

        assertFalse(processed);
        verify(paymentRepository, never()).save(any());
    }

    @Test
    void newPaymentIsProcessed() {
        PaymentEvent event = new PaymentEvent("pay-2", "acct-1", new BigDecimal("100.00"), "USD");
        when(paymentRepository.existsById("pay-2")).thenReturn(false);

        boolean processed = paymentService.process(event);

        assertTrue(processed);
        verify(paymentRepository).save(any(ProcessedPayment.class));
    }
}
