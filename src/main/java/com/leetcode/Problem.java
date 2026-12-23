package com.leetcode;

import java.util.ArrayDeque;

import java.util.Queue;

public class Problem {
    public static int solution(int[] arr) {
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < arr.length; i++) {
            queue.offer(new int[]{i, arr[i]});
        }

        int currTime = 0, res = 0;
        while (!queue.isEmpty()) {
            int a = queue.size();

            while (a > 0) {
                int[] elem = queue.poll();
                currTime++;
                elem[1]--;

                if (elem[1] > 0) {
                    queue.offer(elem);
                } else {
                    res += currTime;
                }

                a--;
            }
        }
        return res;
    }
}
