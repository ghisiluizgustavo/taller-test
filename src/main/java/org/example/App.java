package org.example;

import org.example.payment.Payment;
import org.example.payment.PaymentProcessor;
import org.example.payment.PaymentRepository;
import org.example.payment.PaymentStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App {

    /*
    Title: Payment Statistics Calculator

    Scenario:
    You are asked to implement a small Java program that processes a list of Payment objects. Each payment has:
    - `id` (String)
    - `amount` (double/BigDecimal)
    - `currency` (String)
    - `status` (enum: `PENDING`, `SUCCESS`, `FAILED`)

    Requirements:
    1. Create the `Payment` class with proper encapsulation and `toString()`.
    2. Implement a `PaymentProcessor` class with methods to:
    - Add a new payment. OK
    - Retrieve all payments. OK
    - Retrieve payments filtered by status. OK
    - Calculate statistics:
        - Total number of payments. OK
        - Total amount of successful payments. OK
        - Average amount of successful payments. OK
    3. Demonstrate usage in a `main()` method:
    - Create a few sample payments.
    - Process them.
    - Print statistics.
    4. Bonus (if time allows):
    - Sort payments by amount (descending).
    - Use Java Streams to implement filtering and statistics.
    - Add a simple concurrency simulation: process payments in parallel using `CompletableFuture` or `parallelStream()`.
     */
    public static void main( String[] args ) {
        Payment payment1 = Payment.of("1", new BigDecimal("100"), "USD", PaymentStatus.SUCCESS);
        Payment payment2 = Payment.of("2", new BigDecimal("200"), "USD", PaymentStatus.PENDING);
        Payment payment3 = Payment.of("3", new BigDecimal("300"), "USD", PaymentStatus.FAILED);
        Payment payment4 = Payment.of("4", new BigDecimal("400"), "USD", PaymentStatus.SUCCESS);
        Payment payment5 = Payment.of("5", new BigDecimal("500"), "USD", PaymentStatus.SUCCESS);

        List<Payment> payments = new ArrayList<>();
        payments.add(payment1);
        payments.add(payment2);
        payments.add(payment3);
        payments.add(payment4);
        payments.add(payment5);

        PaymentProcessor paymentProcessor = new PaymentProcessor(new PaymentRepository(payments));

        System.out.println("All payments:");

        for (Payment payment : payments) {
            System.out.println(payment.toString());
        }

        paymentProcessor.addPayment(
            Payment.of("6", new BigDecimal("600"), "USD", PaymentStatus.PENDING)
        );

        paymentProcessor.addPayment(
            Payment.of("7", new BigDecimal("700"), "USD", PaymentStatus.SUCCESS)
        );

        System.out.println("All payments:");
        paymentProcessor.getAllPayments().forEach(System.out::println);

        System.out.println("Payments with status SUCCESS:");
        paymentProcessor.getAllPayments(PaymentStatus.SUCCESS).forEach(System.out::println);

        System.out.println("AVERAGE OF SUCCES:");
        System.out.println(paymentProcessor.averageAmountOfSuccessfulPayments());

    }
}
