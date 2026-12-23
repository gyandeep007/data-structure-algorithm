package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static com.gyan.algorithm.dynamicprogramming.v1.Constants.twoD;

public class PartitionAlgorithm {

    //matrix chain multiplication
    public static int solve1V1(int[] arr, int start, int end) {
        if (start + 1 >= end)
            return 0;

        int ans = Integer.MAX_VALUE;
        for (int k = start + 1; k < end; k++) {
            int temp = solve1V1(arr, start, k) + solve1V1(arr, k, end) + arr[start] * arr[k] * arr[end];
            ans = Math.min(ans, temp);
        }
        return ans;
    }

    //adding memoization
    public static int solve1V2(int[] arr, int start, int end) {
        if (start + 1 >= end)
            return 0;

        if (twoD[start][end] != -1)
            return twoD[start][end];

        int ans = Integer.MAX_VALUE;
        for (int k = start + 1; k < end; k++) {
            int temp = solve1V2(arr, start, k) + solve1V2(arr, k, end) + arr[start] * arr[k] * arr[end];
            ans = Math.min(ans, temp);
        }
        return twoD[start][end] = ans;
    }

    //palindrome partitioning
    public static int solve2v1(String s1, int start, int end) {
        if (start == end || isPalindrome(s1, start, end))
            return 0;

        int minCuts = Integer.MAX_VALUE;
        for (int i = start; i < end; i++) {
            int temp = 1 + solve2v1(s1, start, i) + solve2v1(s1, i + 1, end);
            minCuts = Math.min(minCuts, temp);
        }
        return minCuts;

    }



    public static boolean isPalindrome(String s1, int i, int j) {
        while (i < j) {
            if (s1.charAt(i) != s1.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }

    //evaluate expression to true
    public static int solve3v1(String expr, int start, int end, boolean isTrue) {
        if (start > end)
            return 0;
        if (start == end) {
            if (isTrue)
                return expr.charAt(start) == 'T' ? 1 : 0;
            else
                return expr.charAt(start) == 'F' ? 1 : 0;
        }
        int ways = 0;
        for (int i = start + 1; i < end; i = i + 2) {
            int lf = solve3v1(expr, start, i - 1, false);
            int lt = solve3v1(expr, start, i - 1, true);
            int rf = solve3v1(expr, i + 1, end, false);
            int rt = solve3v1(expr, i + 1, end, true);

            int c = expr.charAt(i);
            if (c == '&') {
                if (isTrue) {
                    ways = ways + lt * rt;
                } else
                    ways = ways + lf * rf + lt * rf + lf * rt;
            } else if (c == '|') {
                if (isTrue)
                    ways = ways + lt * rf + lf * rt + lt * rt;
                else
                    ways = ways + lf * rf;
            } else if (isTrue)
                ways = ways + lf * rt + lt * rf;
            else
                ways = ways + lf * rf + lt * rt;
        }
        return ways;
    }

    public static boolean solve4v1(String s1, String s2) {
        System.out.println("comparing string " + s1 + ":" + s2);
        if (s1.length() != s2.length())
            return false;
        if (s1.equals(s2))
            return true;


        for (int i = 1; i < s1.length(); i++) {
            if ((solve4v1(s1.substring(0, i), s2.substring(0, i)) &&
                    solve4v1(s1.substring(i), s2.substring(i))) ) {
                return true;
            }
            if(solve4v1(s1.substring(0, i), s2.substring(s2.length() - i))
                    && solve4v1(s1.substring(i), s2.substring(0, s2.length()-1))){
                return true;
            }

        }

        return false;
    }

    public static int solve5(String input,String[] words){
     Set<String> wordSet = new HashSet<>();
     for (String word:words)
         wordSet.add(word);
     Map<Integer,Integer> cache = new HashMap<>();
        int minSpaces = numbersInPI(input, 0, wordSet, cache);
        return minSpaces ==Integer.MAX_VALUE?-1:minSpaces;
    }

    public static int numbersInPI(String input, int idx, Set<String> words, Map<Integer,Integer> cache){
        if(idx == input.length())
            return -1;
        if(cache.containsKey(idx))
            return cache.get(idx);

        int minSpaces = Integer.MAX_VALUE;
        for (int i = idx; i <input.length() ; i++) {
            String prefix = input.substring(idx, i + 1);
            if(words.contains(prefix)){
              int  minSpacesInSuffix = numbersInPI(input,i+1,words,cache);
              minSpaces = Math.min(minSpaces,1+minSpacesInSuffix);
            }
        }
        cache.put(idx,minSpaces);
        return cache.get(idx);
    }
}
