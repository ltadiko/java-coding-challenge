package dev.lakshman.hackerrank;

public class ReverseInteger {
    public static void main(String[] args) {
        reverseInt(-12345);
        reverseInt(1_000_000_009); //overflow - reverse > Integer.MAX_VALUE of 2,147,483,647

    }

    private static void reverseInt(int input) {
        long reversed = 0;
        while (input != 0) {
            int lastDigit = input % 10;
            reversed = reversed * 10 + lastDigit;
            input /= 10;
        }
        if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) {
            System.out.println(0);
            return;
        }
        System.out.println(reversed);
    }
}

