package com.grokking.graph;

import java.util.*;

public class Problem {
    public static int numberOfPaths(int n, int[][] corridors) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        int cycle = 0;
        for(int[] corridor:corridors){
            int room1 = corridor[0];
            int room2 = corridor[1];
            graph.computeIfAbsent(room1,k->new HashSet<>()).add(room2);
            graph.computeIfAbsent(room2,k->new HashSet<>()).add(room1);

            cycle+=intersect(graph.get(room1),graph.get(room2));
        }
        return cycle;
    }

    private static int intersect(Set<Integer> room1, Set<Integer> room2) {
        int count=0;
        for (int room:room1){
            if(room2.contains(room)){
                count++;
            }
        }
        return count;
    }

    public static List<String> findItinerary(List<List<String>> tickets) {
        Map<String,List<String>> graph = new HashMap<>();
        for (List<String> ticket:tickets){
            graph.computeIfAbsent(ticket.get(0),k->new ArrayList<>()).add(ticket.get(1));
        }

        for (List<String> value: graph.values()){
            Collections.sort(value);
        }

        List<String> result=new ArrayList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");
        dfs("JFK",graph,result);
        // while (!stack.isEmpty()){
        //     String current = stack.pop();
        //     result.add(current);
        //     List<String> neighbours = graph.remove(current);
        //     if(neighbours != null){
        //     for (String neighbour:neighbours){
        //         stack.push(neighbour);
        //     }
        //     }

        // }
         Collections.reverse(result);
        return result;
    }

    private static void dfs(String current,Map<String,List<String>> map,List<String> result){
        List<String> neighbours = map.get(current);
        while(neighbours != null && !neighbours.isEmpty()){
            String neighbour = neighbours.get(neighbours.size()-1);
            neighbours.remove(neighbours.size()-1);
            dfs(neighbour,map,result);
        }
        result.add(current);
    }
}
