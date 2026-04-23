package dev.lakshman.hackerrank.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class LongestWithoutRepeats {
    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcdbb"));
        assert (lengthOfLongestSubstring("abcabcdbb") == 4);
    }

    // Variable window — longest substring without repeating chars
    private static int lengthOfLongestSubstring(String s) {
//        This map acts as your "memory." It keeps track of how many times each character appears inside your current window.
        Map<Character, Integer> freq = new HashMap<>();

        int left = 0;
        int maxLength = 0;
        char[] chars = s.toCharArray();
        for (int right = 0; right < chars.length; right++) {
            char ch = chars[right];

            freq.merge(ch, 1, Integer::sum); // add to window

//            This is the most important part. If freq.get(ch) > 1,
//            it means the character you just added is a duplicate.
//            You start moving the left pointer and removing characters from the map until that specific duplicate is kicked out of the window.
            // Shrink while duplicate exists
            while (freq.get(ch) > 1) {
                char leftCh = chars[left];
                freq.merge(leftCh, -1, Integer::sum);
                if (freq.get(leftCh) == 0) freq.remove(leftCh);
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
