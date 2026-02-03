package org.example.payment;

import java.util.ArrayList;
import java.util.List;

public class PaymentRepository {

    private final List<Payment> payments;

    public PaymentRepository(List<Payment> payments) {
        this.payments = payments;
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public List<Payment> getAllPayments() {
        return payments;
    }

}
