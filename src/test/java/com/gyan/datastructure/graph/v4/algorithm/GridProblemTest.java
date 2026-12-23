package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.gyan.datastructure.graph.v4.algorithm.GridProblem.Position;

class GridProblemTest {

    @Test
    void minimumPathSum() {
     int[][] grid = {
             {1,3,1},
             {1,5,1},
             {4,2,1}
     };
     GridProblem.allPath(grid);
    }

    @Test
    void minPathSum() {
        int[][] grid = {
                {1,3,1},
                {1,5,1},
                {4,2,1}
        };
        System.out.println(GridProblem.minPathSum(grid));
    }

    @Test
    void minPathSumUtilDP() {
        int[][] grid = {
                {1,3,1},
                {1,5,1},
                {4,2,1}
        };
        System.out.println(GridProblem.minPathSumDp(grid));
    }

    @Test
    void minPathSumTabulation() {
        int[][] grid = {
                {1,3,1},
                {1,5,1},
                {4,2,1}
        };
        System.out.println(GridProblem.minPathSumTabulation(grid));
    }

    @Test
    void solve1() {
        int row =3;
        int col =4;
        int[][] grid= new int[row][col];
        boolean[][] visited= new boolean[row][col];
        Position start = Position.of(0,0);
        Position end = Position.of(row-1,col-1);
        String path = GridProblem.solve1(grid,start,end,"",visited);
        System.out.println(path);
    }

    @Test
    void solve2() {
        int row =3;
        int col =4;
        int[][] grid= new int[row][col];
        boolean[][] visited= new boolean[row][col];
        Position start = Position.of(0,0);
        Position end = Position.of(row-1,col-1);
        List<String> allPaths = new ArrayList<>();
        boolean pathFound = GridProblem.solve2(grid,start,end,"",visited,allPaths);
        if(pathFound) {
            System.out.println("total path found:"+allPaths.size());

            for (String path:allPaths)
               System.out.println(path);
        }
    }

    @Test
    void solve3() {
        System.out.println(GridProblem.solve3(2,3));
    }

    @Test
    void solve4() {
        int[][] dp = new int[3][4];
        Utility.fill2DArray(dp,-1);
        System.out.println(GridProblem.solve4(2,3,dp));

    }

    @Test
    void solve5() {
        System.out.println(GridProblem.solve3(2,3));
    }

    @Test
    void riverSize() {
        int[][] river = {
                {1,0,0,1,0},
                {1,0,1,0,0},
                {0,0,1,0,1},
                {1,0,1,0,1},
                {1,0,1,1,0}
        };
        System.out.println(GridProblem.riverSize(river));
    }

    @Test
    void boggleWord() {
        char[][] board = {
                {'o','a','a','n'},
                {'e','t','a','e'},
                {'i','h','k','r'},
                {'i','f','l','v'}
        };
        List<String> words = Arrays.asList("oath","pea","eat","rain");
        List<String> list = GridProblem.boggleWord(board, words);
        for (String word:list)
            System.out.println(word);
    }

    @Test
    void solve11() {
        int[][] matrix = {
                {0,0,0,0,0,0,0},
                {1,0,0,0,0,0,0},
                {0,0,1,1,1,0,0},
                {0,0,0,0,0,0,0},
                {1,1,1,0,0,1,0},
                {0,0,0,0,0,0,1},
                {0,0,0,0,0,0,0}
        };
        int[] water = GridProblem.solve11(matrix,3);
        Utility.printArray(water);
    }

    @Test
    void solve12() {
        int[][] matrix = {
                {1,1,1,0,1,0},
                {0,0,0,0,0,1},
                {0,1,1,1,0,1},
                {0,0,0,1,0,1},
                {0,1,1,1,0,1},
                {0,0,0,0,0,1}
        };
        System.out.println(GridProblem.solve12(matrix));
    }

    @Test
    void solve12V1() {
        int[][] matrix = {
                {1,1,1,0,1,0},
                {0,0,0,0,0,1},
                {0,1,1,1,0,1},
                {0,0,0,1,0,1},
                {0,1,1,1,0,1},
                {0,0,0,0,0,1}
        };
        System.out.println(GridProblem.solve12V1(matrix));
    }


//            [{0,0}, {1,0}, {2,0}, {2,1}, {2,2}]
//            [{0,0}, {1,0}, {1,1}, {2,1}, {2,2}]
//            [{0,0}, {1,0}, {1,1}, {1,2}, {2,2}]
//            [{0,0}, {0,1}, {1,1}, {2,1}, {2,2}]
//            [{0,0}, {0,1}, {1,1}, {1,2}, {2,2}]
//            [{0,0}, {0,1}, {0,2}, {1,2}, {2,2}]
}
