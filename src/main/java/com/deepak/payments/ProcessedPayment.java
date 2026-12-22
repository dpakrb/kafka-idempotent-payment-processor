package com.deepak.payments;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "processed_payments")
public class ProcessedPayment {

    @Id
    private String paymentId;

    private String accountId;
    private BigDecimal amount;
    private String currency;
    private Instant processedAt;

    protected ProcessedPayment() {
    }

    public ProcessedPayment(PaymentEvent event) {
        this.paymentId = event.paymentId();
        this.accountId = event.accountId();
        this.amount = event.amount();
        this.currency = event.currency();
        this.processedAt = Instant.now();
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getAccountId() {
        return accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public Instant getProcessedAt() {
        return processedAt;
    }
}
