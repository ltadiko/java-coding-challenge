package dev.lakshman.hackerrank.sealed;

public sealed interface PaymentResult permits PaymentResult.Success, PaymentResult.Failure {
    record Success(String transactionId) implements PaymentResult {}
    record Failure(String transactionId) implements PaymentResult {}

}
