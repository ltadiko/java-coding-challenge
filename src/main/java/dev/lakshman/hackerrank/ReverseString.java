package dev.lakshman.hackerrank;

public class ReverseString {
    public static void main(String[] args) {
        String input = "Hello";
        char[] inputChars = input.toCharArray();
        StringBuilder reversed = new StringBuilder();
        for (int i = inputChars.length - 1; i >= 0; i--) {
            reversed.append(inputChars[i]);
        }
        System.out.println(reversed);
        System.out.println(new StringBuilder(input).reverse());
    }
}
