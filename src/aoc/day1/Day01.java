package aoc.day1;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import aoc.util.Input;

public class Day01 {

    private static long part1(List<String> input) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : input) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        PriorityQueue<String> pq = new PriorityQueue<>(
                Comparator.comparingInt(map::get));

        for (String s : map.keySet()) {
            pq.offer(s);

            if (pq.size() > 3) {
                pq.poll();
            }
        }

        long result = 1;

        while (!pq.isEmpty()) {
            result *= Integer.parseInt(pq.poll());
        }

        return result;
    }

    private static long part2(List<String> input) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : input) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        PriorityQueue<String> pq = new PriorityQueue<>(
                Comparator.comparingInt(map::get).reversed());

        for (String s : map.keySet()) {
            pq.offer(s);

            if (pq.size() > 3) {
                pq.poll();
            }
        }

        long result = 1;

        while (!pq.isEmpty()) {
            result *= Integer.parseInt(pq.poll());
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        List<String> lines = Input.lines(1);
        System.out.println(lines.size());
        System.out.println(lines.get(0));

        System.out.println("Answer Part 1: " + part1(lines));
        System.out.println("Answer Part 2: " + part2(lines));
    }
}
