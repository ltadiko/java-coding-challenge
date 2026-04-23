package dev.lakshman.hackerrank;

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.time.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;


public class Solution {

    static class Payment {
        /* The payment ID. */
        private final String paymentId;
        /* The timestamp of the payment processing start. */
        private final Instant timestamp;
        /* The hashed card number used for the payment. */
        private final String hashedCardNumber;

        public Payment(String paymentId, Instant timestamp, String hashedCardNumber) {
            this.paymentId = paymentId;
            this.timestamp = timestamp;
            this.hashedCardNumber = hashedCardNumber;
        }

        public String getPaymentId() {
            return paymentId;
        }

        public Instant getTimestamp() {
            return timestamp;
        }

        public String getHashedCardNumber() {
            return hashedCardNumber;
        }
    }


    interface VelocityProvider {

        /**
         * This method is called during the payment risk assessment.
         *
         * It returns how many times the card in the Payment has been seen in the last minutes/seconds/hours as
         * defined in the {@code duration} parameter at the time of the payment processing start.
         *
         * @param payment  The payment being processed
         * @param duration The interval to count
         * @return The number of times the card was used in the interval defined in duration.
         */
        int getCardUsageCount(Payment payment, Duration duration);


        /**
         * After the payment is processed this method is called.
         *
         * @param payment The payment that has been processed.
         */
        void registerPayment(Payment payment);

        /**
         * @return Instance of a Velocity provider
         */
        static VelocityProvider getProvider() {
            return new VelocityProviderImpl();
        }
    }

    static class VelocityProviderFixImpl implements VelocityProvider {

        // 1. Thread-Safe Storage: ConcurrentHashMap combined with ConcurrentLinkedDeque
        private final Map<String, Deque<Instant>> cardTransactions = new ConcurrentHashMap<>();

        @Override
        public int getCardUsageCount(Payment payment, Duration duration) {
            String cardHash = payment.getHashedCardNumber();
            Deque<Instant> transactions = cardTransactions.get(cardHash);

            // Fail fast if no history exists
            if (transactions == null || transactions.isEmpty()) {
                return 0;
            }

            Instant queryTime = payment.getTimestamp();
            Instant beginTime = queryTime.minus(duration);
            int count = 0;

            // 2. Performance Optimization: Iterate backwards.
            // Since we add to the end, the end has the newest transactions.
            // The ConcurrentLinkedDeque iterator is weakly consistent and thread-safe.
            Iterator<Instant> descendingIterator = transactions.descendingIterator();

            while (descendingIterator.hasNext()) {
                Instant txnTime = descendingIterator.next();

                // As soon as we reach a transaction older than our window, stop counting!
                if (txnTime.isBefore(beginTime)) {
                    break;
                }

                // Ensure we don't count transactions in the future (edge case)
                if (!txnTime.isAfter(queryTime)) {
                    count++;
                }
            }

            return count;
        }

        @Override
        public void registerPayment(Payment payment) {
            final String cardHashNumber = payment.getHashedCardNumber();
            Instant currentInstant = payment.getTimestamp();

            // initialize the list for first time transaction or add the instant time

            cardTransactions.computeIfAbsent(cardHashNumber, k -> new ConcurrentLinkedDeque<>())
                    .add(currentInstant);
        }
    }

        static class VelocityProviderImpl implements VelocityProvider {

        private final Map<String, List<Instant>> cardTransactions = new ConcurrentHashMap<>();

        @Override
        public int getCardUsageCount(Payment payment, Duration duration) {
            List<Instant> transactionInstants = cardTransactions.get(payment.getHashedCardNumber());
            // Return 0 when there are no previous transactions
            if(transactionInstants == null || transactionInstants.size() ==0){
                return 0;
            }
            Instant queryTime = payment.getTimestamp();
            Instant beginTime = queryTime.minus(duration);

            synchronized(transactionInstants){
                return (int) transactionInstants.stream()
                        .filter(transactionTime -> !transactionTime.isBefore(beginTime) && !transactionTime.isAfter(queryTime))
                        .count();

            }

        }

        @Override
        public void registerPayment(Payment payment) {
            final String cardHashNumber = payment.getHashedCardNumber();
            Instant currentInstant = payment.getTimestamp();

            // initialize the list for first time transaction or add the instant time

            cardTransactions.computeIfAbsent(cardHashNumber, k -> new ArrayList<>())
                    .add(currentInstant);
        }
    }


//        static class RedisVelocityProviderImpl implements VelocityProvider {
//
//            private final JedisPool jedisPool;
//            private final EventPublisher eventPublisher; // Abstraction for Kafka/RabbitMQ
//
//            // Time-To-Live (TTL): 24 hours in seconds.
//            // Ensures keys for inactive cards naturally expire, preventing memory leaks in Redis.
//            private static final int KEY_TTL_SECONDS = 86400;
//
//            public RedisVelocityProviderImpl(JedisPool jedisPool, EventPublisher eventPublisher) {
//                this.jedisPool = jedisPool;
//                this.eventPublisher = eventPublisher;
//            }
//
//            /**
//             * Generates a consistent Redis key for a specific card.
//             */
//            private String getKey(String cardHash) {
//                return "velocity:card:" + cardHash;
//            }
//
//            @Override
//            public int getCardUsageCount(Payment payment, Duration duration) {
//                String redisKey = getKey(payment.getHashedCardNumber());
//                long queryTimeMs = payment.getTimestamp().toEpochMilli();
//                long windowStartMs = queryTimeMs - duration.toMillis();
//
//                try (Jedis jedis = jedisPool.getResource()) {
//
//                    // 1. Housekeeping: Drop transactions older than our time window.
//                    // This prevents the Sorted Set from growing indefinitely.
//                    jedis.zremrangeByScore(redisKey, 0, windowStartMs - 1);
//
//                    // 2. Count: Get the exact number of transactions in the relevant window.
//                    // Redis ZCOUNT operates in O(log(N)) time, making it incredibly fast.
//                    long count = jedis.zcount(redisKey, windowStartMs, queryTimeMs);
//
//                    return (int) count;
//                }
//                // Note for interview: In a strict latency environment (<10ms),
//                // I would combine the zremrange and zcount into a single Redis Lua script
//                // to reduce it to a single network round-trip.
//            }
//
//            @Override
//            public void registerPayment(Payment payment) {
//                String redisKey = getKey(payment.getHashedCardNumber());
//                long timestampMs = payment.getTimestamp().toEpochMilli();
//
//                // We use the unique Payment ID as the value.
//                // If two transactions happen on the exact same millisecond,
//                // using a UUID ensures Redis doesn't overwrite the first one.
//                String uniqueTxnId = payment.getPaymentId();
//
//                try (Jedis jedis = jedisPool.getResource()) {
//
//                    // We use a Pipeline to send multiple commands to Redis in a single network trip.
//                    Pipeline pipeline = jedis.pipelined();
//
//                    // 1. Add to the Sorted Set (Score = Timestamp, Value = Payment ID)
//                    pipeline.zadd(redisKey, timestampMs, uniqueTxnId);
//
//                    // 2. Refresh the TTL on the key so it stays alive as long as it's active
//                    pipeline.expire(redisKey, KEY_TTL_SECONDS);
//
//                    // Execute the pipeline
//                    pipeline.sync();
//                }
//
//                // 3. Asynchronous Write-Behind
//                // We do NOT block the checkout flow by writing to PostgreSQL/Cassandra here.
//                // Instead, we fire a non-blocking event to Kafka, which a consumer will pick up
//                // and safely write to the database later.
//                eventPublisher.publishAsync("payment-transactions-topic", payment);
//            }
//        }

        /**
         * Mock interface representing a distributed message broker (e.g., Apache Kafka)
         */
        interface EventPublisher {
            void publishAsync(String topic, Payment payment);
        }

    public static void main(String args[]) throws Exception {
        final VelocityProvider velocityProvider = VelocityProvider.getProvider();

        try (final Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                final String assoc = scanner.next();
                final String[] split = assoc.split(":");

                final String operation = split[0];

                if (split.length == 3 && "register".equals(operation)) {
                    final long timestamp = Long.parseLong(split[1]);
                    final String hashedCardNumber = split[2];
                    final Payment payment = new Payment(UUID.randomUUID().toString(), Instant.ofEpochMilli(timestamp), hashedCardNumber);

                    velocityProvider.registerPayment(payment);
                } else if (split.length == 4 &&  "get".equals(operation)) {
                    final long queryTime = Long.parseLong(split[1]);
                    final String hashedCardNumber = split[2];
                    final long durationInSeconds = Long.parseLong(split[3]);
                    System.out.println(velocityProvider.getCardUsageCount(new Payment(UUID.randomUUID().toString(), Instant.ofEpochMilli(queryTime), hashedCardNumber), Duration.ofSeconds(durationInSeconds)));
                } else {
                    throw new RuntimeException("Invalid test input");
                }
            }
        }
    }
}