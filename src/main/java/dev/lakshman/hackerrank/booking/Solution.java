package dev.lakshman.hackerrank.booking;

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

public class Solution {

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int startCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> start = IntStream.range(0, startCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        int stopCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> stop = IntStream.range(0, stopCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        int result = Result.getMaxTrafficTime(start, stop);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

class Result {

    public static int getMaxTrafficTime(List<Integer> start, List<Integer> stop) {
        // Map to store net change in traffic at each second
        // Using TreeMap to keep keys (time) sorted automatically
        Map<Integer, Integer> timeline = new TreeMap<>();

        for (int i = 0; i < start.size(); i++) {
            int startTime = start.get(i);
            int stopTime = stop.get(i);

            // Increment traffic at start second
            timeline.put(startTime, timeline.getOrDefault(startTime, 0) + 1);

            // Since it's inclusive [start, stop], the client leaves
            // at the beginning of stop + 1
            timeline.put(stopTime + 1, timeline.getOrDefault(stopTime + 1, 0) - 1);
        }

        int maxTraffic = 0;
        int currentTraffic = 0;
        int earliestSecond = 0;

        for (Map.Entry<Integer, Integer> entry : timeline.entrySet()) {
            int time = entry.getKey();
            int change = entry.getValue();

            currentTraffic += change;

            // We only care about max traffic before the "exit" second (stopTime + 1)
            // But since stop + 1 is always > start, the natural order of TreeMap
            // handles the progression correctly.
            if (currentTraffic > maxTraffic) {
                maxTraffic = currentTraffic;
                earliestSecond = time;
            }
        }

        return earliestSecond;
    }
}




