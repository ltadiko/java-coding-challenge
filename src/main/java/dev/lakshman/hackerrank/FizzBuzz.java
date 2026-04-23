package dev.lakshman.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.stream.IntStream;

public class FizzBuzz {
    private static final String FIZZ_BUZZ = "FizzBuzz";
    private static final String FIZZ = "Fizz";
    private static final String BUZZ = "Buzz";

    public static void main(String[] args) throws IOException {
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in))) {
            int n = Integer.parseInt(bufferedReader.readLine().trim());
            fizzBuzz(n);
        }
    }

    static void fizzBuzz(int n) {
        for (int i = 1; i <= n; i++) {
            boolean isDivisibleByThree = i % 3 == 0;
            boolean isDivisibleByFive = i % 5 == 0;
            if (isDivisibleByThree && isDivisibleByFive) {
                System.out.println(FIZZ_BUZZ);
            } else if (isDivisibleByThree) {
                System.out.println(FIZZ);
            } else if (isDivisibleByFive) {
                System.out.println(BUZZ);
            } else {
                System.out.println(i);
            }
        }
    }

    static void fizzBuzzUsingStreams(int n) {
        IntStream.range(1, n + 1)
                .mapToObj(i -> {
                    boolean isDivisibleByThree = i % 3 == 0;
                    boolean isDivisibleByFive = i % 5 == 0;
                    if (isDivisibleByThree && isDivisibleByFive) {
                        return FIZZ_BUZZ;
                    } else if (isDivisibleByThree) {
                        return FIZZ;
                    } else if (isDivisibleByFive) {
                        return BUZZ;
                    } else {
                        return String.valueOf(i);
                    }
                })
                .forEach(System.out::println);
    }
}
