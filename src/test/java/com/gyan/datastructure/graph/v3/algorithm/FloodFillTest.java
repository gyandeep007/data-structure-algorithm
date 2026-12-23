package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class FloodFillTest {

    @Test
    void solve() {
        int[][] grid = {
                {0,0,0,1,1},
                {0,1,0,0,0},
                {1,1,0,1,0},
                {1,0,1,1,1},
                {0,0,1,1,0}
        };
        int[][] grid1 = {
                {1,1},
                {1,0}
        };
        int ans = FloodFill.biggestIsland(grid1);
        System.out.println(ans);
    }

    @Test
    void countIsland() {
        int[][] grid = {
                {0,0,0,1,1},
                {0,1,0,0,0},
                {1,1,0,1,0},
                {1,0,1,1,1},
                {0,0,1,1,0}
        };
        System.out.println("number of island :"+FloodFill.countIsland(grid));
    }

    @Test
    void colorIsland() {
        int[][] grid = {
                {0,0,0,1,1},
                {0,1,0,0,0},
                {1,1,0,1,0},
                {1,0,1,1,1},
                {0,0,1,1,0}
        };
        FloodFill.colorIsland(grid);
        Utility.print2DArray(grid,"row","col");
    }

    @Test
    void countBiggestIsland() {
        int[][] grid = {
                {0,0,0,1,1},
                {0,1,0,0,0},
                {1,1,0,1,0},
                {1,0,1,1,1},
                {0,0,1,1,0}
        };

        System.out.println("Biggest island :"+FloodFill.countBiggestIsland(grid));
        Utility.print2DArray(grid,"row","col");
    }

    @Test
    void testColorIsland() {
    }

    @Test
    void testSolve() {
        Map<String, List<String>> graph = new HashMap<>();
        graph.put("a", Arrays.asList("b"));
        graph.put("b", Arrays.asList("c"));
        graph.put("c", Arrays.asList("a"));
//        graph.put("e", Arrays.asList("a"));
        Set<String> output = new HashSet<>();
        Set<String> visited = new HashSet<>();
        visited.add("a");
        FloodFill.solve("a",graph,output,visited);
        System.out.println(output);
    }

    @Test
    void sort() {
        Map<String,Integer> ratings = new HashMap<>();
        ratings.put("a",6);
        ratings.put("b",7);
        ratings.put("c",8);
        ratings.put("d",11);
        ratings.put("f",10);
        ratings.put("g",15);
       // List<String> movies = Arrays.asList("g","f","d","c","b","a");
        List<String> movies = Arrays.asList("a","b","c","d","f","g");
        System.out.println(movies);
        FloodFill.sort(movies,ratings);
        System.out.println(movies);
    }
}
