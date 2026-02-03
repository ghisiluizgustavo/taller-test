package org.example.payment;

import java.math.BigDecimal;

public class Payment {

    private String id;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;

    public static Payment of(String id, BigDecimal amount, String currency, PaymentStatus status) {
        return new Payment(id, amount, currency, status);
    }

    private Payment(String id, BigDecimal amount, String currency, PaymentStatus status) {
        this.id = id;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "id=" + id + " amount=" + amount + " currency=" + currency + " status=" + status;
    }
}
