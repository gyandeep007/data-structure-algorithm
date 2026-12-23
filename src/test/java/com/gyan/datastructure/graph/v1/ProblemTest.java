package com.gyan.datastructure.graph.v1;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve1() {
        Graph graph = new AdjacencySet(9);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,2);
        graph.addEdge(3,4);
        graph.addEdge(5,6);
        graph.addEdge(5,7);
        graph.addEdge(7,8);
        int count = Problem.solve1(graph);
        System.out.println(count);
    }

    @Test
    void solve2() {
        Graph graph = new AdjacencySet(4);
        graph.addEdge('A','B');
        graph.addEdge('B','C');
        graph.addEdge('C','D');
      //  graph.addEdge('D','B');
        System.out.println(Problem.solve2(graph));
    }

    @Test
    void streamTest(){
        List<Integer>  numbers = Arrays.asList(1,2,3,4,5);
        numbers.stream().map(c->(char)(c+65)).collect(Collectors.toList());
    }
}
