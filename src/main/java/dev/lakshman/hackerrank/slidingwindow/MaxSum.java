package dev.lakshman.hackerrank.slidingwindow;

public class MaxSum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int k = 4;
        System.out.println(maxSum(arr, k));
    }

    public static int maxSum(int[] arr, int k) {
        int lengthOfArr = arr.length;
        int windowSum = 0;
        if (k > lengthOfArr) return -1;

        // Calculate the first window
        for (int i = 0; i < k; i++) {
            windowSum = windowSum + arr[i];
        }
        int maxSum = windowSum;
        //slide the window by 1 element and calculate the sum of the new window by removing the first element of the previous window and adding the new element
        for (int right = k; right < arr.length; right++) {
            windowSum = windowSum - arr[right - k] + arr[right]; // slide the window by 1 element
            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum;
    }

    // fixed window - max sum of sub array of size k
    // o(n2) time complexity
    public int maxSum_non_sliding_window(int[] arr, int k) {
        int maxSum = 0;
        int lengthOfArr = arr.length;

        if (k > lengthOfArr) return maxSum;

        for (int i = 0; i < arr.length; i++) {
            int currentSum = 0;
            for (int j = i; j < i + k && j < lengthOfArr; j++) {
                currentSum = currentSum + arr[j];
            }
            maxSum = Math.max(currentSum, maxSum);
        }
        return maxSum;
    }

}
