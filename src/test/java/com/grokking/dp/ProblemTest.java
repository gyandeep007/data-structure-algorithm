package com.grokking.dp;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void decodeWays() {
        System.out.println(Problem.decodeWays("226",3));
    }

    @Test
    void minimumFinishTime() {
        int[][] tires = {
                {2,3},{3,4}
        };
        int changeTime = 5;
        int numLaps = 4;
        int result = Problem.minimumFinishTime(tires, changeTime, numLaps);
        System.out.println(result);
    }

    @Test
    void minimumFinishTimeT1() {
        int[][] tires = {
                {1,10},{2,2},{3,4}
        };
        int changeTime = 6;
        int numLaps = 5;
        int result = Problem.minimumFinishTime(tires, changeTime, numLaps);
        System.out.println(result);
    }
    @Test
    void minimumFinishTimeT2() {
        int[][] tires = {
                {99,7}
        };
        int changeTime = 85;
        int numLaps = 95;
        int result = Problem.minimumFinishTime(tires, changeTime, numLaps);
        System.out.println(result);
    }


    @Test
    void isMatchT1() {
        String s = "aab";
        String p = "c*a*b";
        System.out.println(Problem.isMatch(s,p));
    }
    @Test
    void isMatchT2() {
        String s = "aa";
        String p = "c*a*";
        System.out.println(Problem.isMatch(s,p));
    }

    @Test
    void solve21() {
        int[] nums = {2,3,1,1,4};
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        Problem.solve21(nums,0,nums.length-1,dp);
        System.out.println(dp[0]);

    }

    @Test
    void canJump() {
        int[] arr = {2,3,1,1,4};
        System.out.println(Problem.canJump(arr));
    }

    @Test
    void isScramble() {
        String s1= "great";
        String s2 = "rgeat";
        System.out.println(Problem.isScramble(s1,s2));
    }

    @Test
    void testIsScramble() {
        String s1= "abb";
        String s2 = "bba";
        System.out.println(Problem.isScramble(s1,s2));
    }

    @Test
    void countNumbers() {
        String l = "2";
        String r = "7";
        int b = 2;
        System.out.println(Problem.countNumbers(l,r,b));
    }

    @Test
    void generate() {
        int n=5;
        System.out.println(Problem.generate(5));
    }

    @Test
    void rob() {
        int[] nums = {2,3,2};
        System.out.println(Problem.rob(nums));
    }

    @Test
    void burst() {
        int[] balloons = {1,3,1,5,8,1};
        List<Integer> balloonsList = new ArrayList<>();
        balloonsList.addAll(Arrays.stream(balloons).boxed().collect(Collectors.toList()));

        System.out.println(Problem.burst(balloonsList));
        Utility.printArray(balloons);

    }

    @Test
    void maxEnvelopes() {
        int[][] nums= {{1,1},{1,1},{1,1}};
        System.out.println(Problem.maxEnvelopes(nums));
    }


    @Test
    void maxEnvelopes1() {
        int[][] nums= {{30,50},{12,2},{3,4},{12,15}};
        System.out.println(Problem.maxEnvelopes(nums));
    }

    @Test
    void combinationSum4() {
        int target = 4;
        int[] nums={1,2,3};
        System.out.println(Problem.combinationSum4(nums,target));
    }

    @Test
    void combinationSum4V1() {
        int target = 4;
        int[] nums={1,2,3};
        System.out.println(Problem.combinationSum4V1(nums,target));
    }

    @Test
    void maxRotateFunction() {
        int[] arr = {4,3,2,6};
        System.out.println(Problem.maxRotateFunction(arr));
    }

    @Test
    void integerReplacement() {
        System.out.println(Problem.integerReplacement(2147483647));
    }

    @Test
    void checkRecord() {
        List<String> list = Problem.checkRecord(2);
        System.out.println(list);
    }

    @Test
    void minStickers() {
        String[] stickers = {"these","guess","about","garden","him"};
        String target = "atomher";


    }

    @Test
    void logTest(){
        long n=10000000;
        System.out.println(n*Math.log10(n));
    }

    @Test
    void scoringOptions() {
        System.out.println(Problem.scoringOptions(0));
    }

    @Test
    void findUniquePath() {
        int[][] matrix = {
                {0}
        };
    }
}
