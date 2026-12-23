package com.gyan.problemsolving.backtracking;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BacktrackingTest {
  static String max = "";
    @Test
    void solveT1() {
        String s = "aab";
        List<String> list = new ArrayList<>();
        Set<Character> visited = new HashSet<>();
        Backtracking.solve(s,"",list);
        System.out.println(list);
    }
    @Test
    void solveT2() {
        String s = "abc";
        List<String> list = new ArrayList<>();
        Set<Character> visited = new HashSet<>();
        Backtracking.solve(s,"",list);
        System.out.println(list);
    }
    @Test
    void stringTest(){
        char s1 = '5';
        char s2 = '6';

        System.out.println((int)s2);
    }

    @Test
    void solve1() {
        String s = "aab";
        Backtracking.solve1(s,0);
    }

    @Test
    void solve2() {
        int n = 129814999;
        int k = 4;
//        int n = 2544;
//        int k = 2;
//        int n = 7599;
        //int k=2;
      //  int n=213;
        System.out.println(Backtracking.solve3(n,k));
    }

    @Test
    void solve3() {
        int n = 129814999;
        int k = 4;
        char[] input = String.valueOf(n).toCharArray();
         findMaximumNum(input,k);
        System.out.println(max);
    }

    @Test
    void solve4() {
        int n = 129814999;
        int k = 4;
//        int n = 2544;
//        int k = 2;
     //   int n = 14821;
        //int k=2;
        //  int n=213;
        System.out.println(Backtracking.solve3(n,k));
    }

    static void findMaximumNum(char[] str,
                               int k)
    {
        // Return if no swaps left
        if (k == 0)
            return;

        int n = str.length;

        // Consider every digit
        for (int i = 0; i < n - 1; i++)
        {
            // Compare it with all digits
            // after it
            for (int j = i + 1; j < n; j++)
            {
                // if digit at position i
                // is less than digit
                // at position j, swap it
                // and check for maximum
                // number so far and recurse
                // for remaining swaps
                if (str[i] < str[j])
                {
                    // swap str[i] with
                    // str[j]
                    char t = str[i];
                    str[i] = str[j];
                    str[j] = t;

                    // If current num is more
                    // than maximum so far
                    if (String.valueOf(str).compareTo(max) > 0)
                        max = String.valueOf(str);

                    // recurse of the other
                    // k - 1 swaps
                    findMaximumNum(str, k - 1);

                    // Backtrack
                    char c = str[i];
                    str[i] = str[j];
                    str[j] = c;
                }
            }
        }
    }

    @Test
    void solve6() {
        Backtracking.solve6(2,0,"");
    }

    @Test
    void solve7() {
        int[][] arr = {
                {0,1,1,1},
                {0,0,1,0},
                {0,0,1,1},
                {1,0,0,0}
        };
        int n = arr.length;
        Backtracking.solve7(arr,0,0,"",n);
    }

    @Test
    void solve7V1() {
        int[][] arr = {
                {0,1,1,1},
                {0,0,1,0},
                {0,0,1,1},
                {1,0,0,0}
        };
        int n = arr.length;
        Backtracking.solve7V1(arr,0,0,n,"");
    }

    @Test
    void solve8() {
        String str = "nitin";
        Set<String > list = new HashSet<>();
        Backtracking.solve8(str,0,str.length()-1,list);
        System.out.println(list);
    }

    @Test
    void solve9() {
        String s = "catsanddog";
        Set<String> dict = new HashSet<>();
        dict.add("cat");
        dict.add("cats");
        dict.add("and");
        dict.add("sand");
        dict.add("dog");
        List<String> list = new ArrayList<>();
        Backtracking.solve9(s,0,dict,list);
        System.out.println(list);

    }

    @Test
    void solve10() {
        int[][] chess={
                {0,0,0,0},
                {0,0,0,0},
                {0,0,0,0},
                {0,0,0,0}
        };
         Set<String> output = new LinkedHashSet<>();
        Backtracking.solve10(chess,4,0,0,4,output);
    }

    @Test
    void solve() {
        List<String> output = new ArrayList<>();
        Backtracking.solve(1,5,0,"",output);
        System.out.println(output);
    }
}
