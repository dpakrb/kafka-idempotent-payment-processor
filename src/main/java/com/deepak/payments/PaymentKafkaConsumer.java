package com.deepak.payments;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentKafkaConsumer {

    private final PaymentService paymentService;

    public PaymentKafkaConsumer(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @KafkaListener(topics = "${payments.topic:payment-events}", groupId = "${spring.kafka.consumer.group-id:payment-processor}")
    public void consume(PaymentEvent event) {
        paymentService.process(event);
    }
}
