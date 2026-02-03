package org.example.payment;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentProcessor {

    private final PaymentRepository paymentRepository;

    public PaymentProcessor(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public void addPayment(Payment payment) {
        paymentRepository.addPayment(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.getAllPayments();
    }

    public List<Payment> getAllPayments(PaymentStatus status) {
        return paymentRepository.getAllPayments().stream()
                .filter(payment -> payment.getStatus() == status)
                .collect(Collectors.toList());
    }

    public double countTotalPayments() {
        return paymentRepository.getAllPayments().size();
    }

    public BigDecimal averageAmountOfSuccessfulPayments() {
        return getAllPayments(PaymentStatus.SUCCESS).stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(new BigDecimal(getAllPayments(PaymentStatus.SUCCESS).size()));
    }

}
