package com.neetcode;

import java.util.*;

public class FourNumberSum {

    public static Set<List<Integer>> solve(int[] arr, int target) {
        Map<Integer, List<List<Integer>>> table = new HashMap<>();
        Set<List<Integer>> result = new HashSet<>();
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                table.putIfAbsent(sum, new ArrayList<>());
                List<Integer> pair = Arrays.asList(i, j);
                table.get(sum).add(pair);
            }
        }

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                if (table.containsKey(target - sum)) {
                    List<List<Integer>> pairs = table.get(target-sum);
                    for (List<Integer> pair : pairs) {
                        if (i == pair.get(0) || i == pair.get(1) ||
                                j == pair.get(0) || j == pair.get(1)) {
                            continue;
                        }
                        List<Integer> ans = Arrays.asList(arr[i], arr[j], arr[pair.get(0)], arr[pair.get(1)]);
                        Collections.sort(ans);
                        result.add(ans);
                    }
                }
            }

        }
return  result;

    }
}
