package com.grokking.graph.bfs;

import java.util.*;
import java.util.stream.Collectors;

public class Problem {
    //open the lock
    static Map<Character,Character> nextDigit = Map.of(
            '0', '1',
            '1', '2',
            '2', '3',
            '3', '4',
            '4', '5',
            '5', '6',
            '6', '7',
            '7', '8',
            '8', '9',
            '9', '0'
    );
    static Map<Character,Character> prevDigit = nextDigit.entrySet().stream().collect(Collectors.toMap(Map.Entry::getValue,Map.Entry::getKey));

    public static int numSteps(String targetCombo, List<String> trappedCombos){
        Set<String> trappedComboSet = new HashSet<>(trappedCombos);
        Map<String,Integer> steps = new HashMap<>();
        steps.put("0000",1);
        Queue<String> queue = new ArrayDeque<>();
        queue.add("0000");
        while (!queue.isEmpty()) {
            String top = queue.poll();
            for (int i = 0; i < 4; i++) {
                String newCombo = top.substring(0, i).concat(String.valueOf(nextDigit.get(top.charAt(i)))).concat(top.substring(i + 1));
                System.out.println(newCombo);
                if (!trappedComboSet.contains(newCombo) && !steps.containsKey(newCombo)) {
                    queue.offer(newCombo);
                    steps.put(newCombo, steps.get(top) + 1);
                    if (newCombo.equals(targetCombo)) {
                        return steps.get(newCombo);
                    }
                }
                newCombo = top.substring(0, i).concat(String.valueOf(prevDigit.get(top.charAt(i)))).concat(top.substring(i + 1));
                System.out.println(newCombo);
                if (!trappedComboSet.contains(newCombo) && !steps.containsKey(newCombo)) {
                    queue.offer(newCombo);
                    steps.put(newCombo, steps.get(top) + 1);
                    if (newCombo.equals(targetCombo)) {
                        return steps.get(newCombo);
                    }
                }
            }
        }
        return -1;
    }
}
