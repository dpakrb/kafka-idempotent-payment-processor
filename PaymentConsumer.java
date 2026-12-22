package com.deepak.payments;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/** Idempotent Kafka consumer: deduplicates by paymentId before applying business effect. */
public class PaymentConsumer {
  private final Set<String> processed = ConcurrentHashMap.newKeySet();
  public boolean onPayment(String paymentId, long amountCents) {
    if (!processed.add(paymentId)) return false; // duplicate delivery, skip
    // persist payment + outbox event in one DB transaction in production
    return true;
  }
}
