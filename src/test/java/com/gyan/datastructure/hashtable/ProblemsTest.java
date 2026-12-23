package com.gyan.datastructure.hashtable;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemsTest {

    @Test
    void getMajorityElement() {
        int[] arr = {1,3,2,5,1,3,1,5,1};
        int actual = Problems.getMajorityElement(arr, 3);
        assertEquals(1,actual);
    }

    @Test
    void isAnagram1() {
        String s = "race";
        String t = "care";
        boolean actual = Problems.isAnagram(s, t);
        assertEquals(true,actual);
    }

    @Test
    void isAnagram2() {
        String s = "tulip";
        String t = "lipid";
        boolean actual = Problems.isAnagram(s, t);
        assertEquals(false,actual);
    }

    @Test
    void maxSubarrayLength() {
        int[] arr = {15,-2,2,-8,1,7,10,23};
        int actual = Problems.maxSubarrayLength(arr);
        assertEquals(5,actual);
    }

    @Test
    void countSubarraySumK() {
    }

    @Test
    void solve1() {
     int[] arr = {1,2,3,4};
     int sum = 5;
     Problems.solve1(arr,sum);
    }

    @Test
    void minimumAreaRectangle() {
        int[][] points = {
                {1,1},
                {1,3},
                {3,1},
                {3,3},
                {4,1},
                {4,3}
        };
        System.out.println(Problems.minimumAreaRectangle(points));
    }
    @Test
    void minimumAreaRectangle1() {
        int[][] points = {
                {2,6},
                {2,1},
                {2,10},
                {9,18},
                {9,22}
        };
        System.out.println(Problems.minimumAreaRectangle(points));
    }

    @Test
    void solve() {
        String input = "abba";
        System.out.println(Problems.solve(input));
    }

    @Test
    void solve2() {
        String text = "thequickbrownfox";
        String[] words = {
         "the","quickbrown","fox","quick","brown"
        };

        System.out.println(Problems.solve2(text,words));
    }
}
