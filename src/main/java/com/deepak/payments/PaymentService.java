package com.deepak.payments;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public boolean process(PaymentEvent event) {
        if (paymentRepository.existsById(event.paymentId())) {
            return false;
        }
        paymentRepository.save(new ProcessedPayment(event));
        return true;
    }
}
