package dev.lakshman.hackerrank;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    private static final int[] nums = {2, 7, 11, 15, 7, 3, 6};
    private static final int target = 9;

    public static void main(String[] args) {
        twoSum(nums, target);
    }

    static void twoSum(int[] nums, int target) {
        Map<Integer, Integer> numToIndexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numToIndexMap.containsKey(complement)) {
                System.out.println("[" + numToIndexMap.get(complement) + ", " + i + "]");
            }
            numToIndexMap.put(nums[i], i);
        }
    }
}

