package com.gyan.algorithm.backtracking;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.AdjacencyMatrix;
import com.gyan.datastructure.graph.v3.impl.Edge;
import com.gyan.datastructure.graph.v3.impl.EdgeList;
import com.gyan.datastructure.tree.v1.binarytree.Node;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BacktrackProblemsTest {
    // test case for the program to generate all permutation of string
    @Test
    void solve1() {
        String s = "abc";
        BacktrackProblems.solve1(s,0,3);
    }


    @Test
    void testSolve1() {
    }

    @Test
    void testSolve11() {
    }

    @Test
    void nQueen() {
        int n =4;
        int[][] chess = new int[n][n];
        List<String> output = new ArrayList<>();
        BacktrackProblems.nQueen(chess,0,n,"",output);

        for (String s : output) {
            System.out.println(s);
        }

    }

    @Test
    void allHamiltonPath1() {
        int n=6;
        Graph graph = new AdjacencyMatrix(n, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(0,3);
        graph.addEdge(1,2);
        graph.addEdge(1,4);
        graph.addEdge(1,5);
        graph.addEdge(2,3);
        graph.addEdge(2,5);
        graph.addEdge(3,5);
        graph.addEdge(4,5);
        boolean[] visited = new boolean[n];
        List<String> output = new ArrayList<>();
        BacktrackProblems.allHamiltonPath(graph,0,0,n,visited,"",output);
        for (String s : output) {
            System.out.println(s);
        }
    }

    @Test
    void allHamiltonPath2() {
        int n=3;
        Graph graph = new AdjacencyMatrix(n, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(1,2);
        boolean[] visited = new boolean[n];
        List<String> output = new ArrayList<>();
        BacktrackProblems.allHamiltonPath(graph,0,0,n,visited,"",output);
        for (String s : output) {
            System.out.println(s);
        }
    }

    @Test
    void allHamiltonPath3() {
        int n=5;
        Graph graph = new AdjacencyMatrix(n, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,3);
        graph.addEdge(0,4);
        graph.addEdge(1,2);
        graph.addEdge(1,4);
        graph.addEdge(2,3);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        boolean[] visited = new boolean[n];
        List<String> output = new ArrayList<>();
        BacktrackProblems.allHamiltonPath(graph,0,0,n,visited,"",output);
        for (String s : output) {
            System.out.println(s);
        }
    }

    @Test
    void hamiltonPath() {
        int n=6;
        Graph graph = new AdjacencyMatrix(n, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(0,3);
        graph.addEdge(1,2);
        graph.addEdge(1,4);
        graph.addEdge(1,5);
        graph.addEdge(2,3);
        graph.addEdge(2,5);
        graph.addEdge(3,5);
        graph.addEdge(4,5);
        boolean[] visited = new boolean[n];

        String hamiltonPath = BacktrackProblems.hamiltonPath(graph, 0, 0, n, visited, "");
        System.out.println(hamiltonPath);
    }

    @Test
    void hamiltonPath1() {
        int n=3;
        Graph graph = new AdjacencyMatrix(n, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(1,2);
        graph.addEdge(2,0);
        boolean[] visited = new boolean[n];
        String hamiltonPath = BacktrackProblems.hamiltonPath(graph, 0, 0, n, visited, "");
       System.out.println(hamiltonPath);
    }

    @Test
    void hamiltonPath2() {
        int n=5;
        Graph graph = new AdjacencyMatrix(n, Graph.GraphType.UNDIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,3);
        graph.addEdge(0,4);
        graph.addEdge(1,2);
        graph.addEdge(1,4);
        graph.addEdge(2,3);
        graph.addEdge(2,4);
        graph.addEdge(3,4);
        boolean[] visited = new boolean[n];
        String hamiltonPath = BacktrackProblems.hamiltonPath(graph, 0, 0, n, visited, "");
        System.out.println(hamiltonPath);
    }

    @Test
    void nQueenV1() {
        int n =4;
        int[][] chess = new int[n][n];
        String path = BacktrackProblems.nQueenV1(chess, 0, 0, n, "");
        System.out.println(path);
    }

    @Test
    void kColorable() {
        List<Edge> edges = Arrays.asList(
                new Edge(0, 1),
                new Edge(0, 4),
                new Edge(0, 5),
                new Edge(4, 5),
                new Edge(1, 4),
                new Edge(1, 3),
                new Edge(2, 3),
                new Edge(2, 4)
        );
        int n=6;
        Graph graph = new EdgeList(n, Graph.GraphType.UNDIRECTED);
        for (Edge edge : edges) {
            graph.addEdge(edge.vertex,edge.neighbour);
        }
        int[] color = new int[n];
        BacktrackProblems.kColorable(graph,color,0,n,3);


    }

    @Test
    void graphColoring() {
        List<Edge> edges = Arrays.asList(
                new Edge(0, 1),
                new Edge(0, 4),
                new Edge(0, 5),
                new Edge(4, 5),
                new Edge(1, 4),
                new Edge(1, 3),
                new Edge(2, 3),
                new Edge(2, 4)
        );
        int n=6;
        Graph graph = new EdgeList(n, Graph.GraphType.UNDIRECTED);
        for (Edge edge : edges) {
            graph.addEdge(edge.vertex,edge.neighbour);
        }
        Map<Integer, Integer> integerIntegerMap = BacktrackProblems.graphColoring(graph, n);
        System.out.println(integerIntegerMap);
    }

    @Test
    void knightTour() {
        int n=5;
        int[][] graph = new int[n][n];
        int x = 0;
        int y = 0;
        graph[x][y] = 1;
        BacktrackProblems.knightTour1(graph,0,0,n*n,1);
    }

    @Test
    void solveMaze() {
        int[][] maze = {
                {0,0,0,1},
                {0,1,0,0},
                {0,1,0,1},
                {0,0,0,0}
        };
        BacktrackProblems.solveMaze(maze,0,0,3,3,"");
    }@Test
    void solveMazeT1() {
        int[][] maze = {
                { 1, 1, 1, 1 },
                { 1, 1, 0, 1 },
                { 0, 1, 0, 1 },
                { 1, 1, 1, 1 }
        };
        BacktrackProblems.solveMaze(maze,0,0,3,3,"");
    }

    @Test
    void solveMaze1() {
        int[][] maze = {
                {0,0,0,1},
                {0,1,0,0},
                {0,1,0,1},
                {0,0,0,0}
        };
       String path = BacktrackProblems.solveMaze1(maze,0,0,3,3,"");
        System.out.println(path);
    }

    @Test
    void printGrid() {
        int[][] board = {
                {5,3,4,6,7,8,9,1,2},
                {6,7,2,1,9,5,3,4,8},
                {1,9,8,3,4,2,5,6,7},
                {8,5,9,7,6,1,4,2,3},
                {4,2,6,8,5,3,7,9,1},
                {7,1,3,9,2,4,8,5,6},
                {9,6,1,5,3,7,2,8,4},
                {2,8,7,4,1,9,6,3,5},
                {3,4,5,2,8,6,1,7,9}
        };
        BacktrackProblems.printGrid(board,5,5);
    }

    @Test
    void m1(){
        System.out.println(5/3*3);
    }

    @Test
    void solveSudoku() {
        int[][] board = {
                {5,3,0,0,7,0,0,0,0},
                {6,0,0,1,9,5,0,0,0},
                {0,9,8,0,0,0,0,6,0},
                {8,0,0,0,6,0,0,0,3},
                {4,0,0,8,0,3,0,0,1},
                {7,0,0,0,2,0,0,0,6},
                {0,6,0,0,0,0,2,8,0},
                {0,0,0,4,1,9,0,0,5},
                {0,0,0,0,8,0,0,7,9}
        };
        BacktrackProblems.solveSudoku(board,0,0);
    }

    @Test
    void solve2() {
        Node node1 = new Node(4);
        Node node2 = new Node(0);
        Node node3 = new Node(1);
        Node node4 = new Node(7);
        Node node5 = new Node(2);
        Node node6 = new Node(0);
        Node node7 = new Node(3);
        Node node8 = new Node(8);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node3.left = node5;
        node3.right = node6;
        node5.left = node7;
        node5.right = node8;

        boolean b = BacktrackProblems.solve2(node1);
        System.out.println("path exist "+b);

    }

    @Test
    void solve2V1() {
        Node node1 = new Node(4);
        Node node2 = new Node(0);
        Node node3 = new Node(1);
        Node node4 = new Node(7);
        Node node5 = new Node(2);
        Node node6 = new Node(0);
        Node node7 = new Node(3);
        Node node8 = new Node(8);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node3.left = node5;
        node3.right = node6;
        node5.left = node7;
        node5.right = node8;

        String path = BacktrackProblems.solve2V1(node1);
        System.out.println("path exist "+path);
    }

    @Test
    void solve2V1T1() {
        Node node1 = new Node(4);
        Node node2 = new Node(0);
        Node node3 = new Node(1);
        Node node4 = new Node(7);
        Node node5 = new Node(2);
        Node node6 = new Node(0);
        Node node7 = new Node(0);
        Node node8 = new Node(0);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node3.left = node5;
        node3.right = node6;
        node5.left = node7;
        node5.right = node8;

        String path = BacktrackProblems.solve2V1(node1);
        System.out.println("path exist "+path);
    }

    @Test
    void solve2V2() {
        Node node1 = new Node(4);
        Node node2 = new Node(0);
        Node node3 = new Node(1);
        Node node4 = new Node(7);
        Node node5 = new Node(0);
        Node node6 = new Node(0);
        Node node7 = new Node(0);
        Node node8 = new Node(0);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node3.left = node5;
        node3.right = node6;
//        node5.left = node7;
//        node5.right = node8;

        String path = BacktrackProblems.solve2V2(node1);
        System.out.println("path exist "+path);
    }

    @Test
    void countNQueens() {
        int[][] chess=new int[4][4];
        System.out.println(BacktrackProblems.countNQueens(chess,0,4));
    }

    @Test
    void solveSudokuColumnWise() {
        int[][] board = {
                {5,3,0,0,7,0,0,0,0},
                {6,0,0,1,9,5,0,0,0},
                {0,9,8,0,0,0,0,6,0},
                {8,0,0,0,6,0,0,0,3},
                {4,0,0,8,0,3,0,0,1},
                {7,0,0,0,2,0,0,0,6},
                {0,6,0,0,0,0,2,8,0},
                {0,0,0,4,1,9,0,0,5},
                {0,0,0,0,8,0,0,7,9}
        };
        BacktrackProblems.solveSudokuColumnWise(board,0,0);
    }

    @Test
    void testNQueenV1() {
    }

    @Test
    void testKColorable() {
    }

    @Test
    void solveSudoku1() {
        int[][] board = {
                {5,3,0,0,7,0,0,0,0},
                {6,0,0,1,9,5,0,0,0},
                {0,9,8,0,0,0,0,6,0},
                {8,0,0,0,6,0,0,0,3},
                {4,0,0,8,0,3,0,0,1},
                {7,0,0,0,2,0,0,0,6},
                {0,6,0,0,0,0,2,8,0},
                {0,0,0,4,1,9,0,0,5},
                {0,0,0,0,8,0,0,7,9}
        };
        BacktrackProblems.solveSudoku1(board,0,0);
    }
}
