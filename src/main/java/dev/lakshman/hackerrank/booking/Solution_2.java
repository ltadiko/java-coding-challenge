import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;


class Result {
    public static int maximumRequests(int window, List<Integer> timestamps) {
        int maxCount = 0;
        int left = 0;
        int n = timestamps.size();

        for (int right = 0; right < n; right++) {
            // A valid window is [x, x + window - 1].
            // If the difference between the current timestamp and the
            // leftmost timestamp exceeds window - 1, move the left pointer.
            while (timestamps.get(right) - timestamps.get(left) > window - 1) {
                left++;
            }

            // Calculate current window size and update max
            int currentCount = right - left + 1;
            maxCount = Math.max(maxCount, currentCount);
        }

        return maxCount;
    }
}

public class Solution_2 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int window = Integer.parseInt(bufferedReader.readLine().trim());

        int timestampsCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> timestamps = IntStream.range(0, timestampsCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        int result = Result.maximumRequests(window, timestamps);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
