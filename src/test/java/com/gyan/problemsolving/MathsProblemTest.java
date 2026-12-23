package com.gyan.problemsolving;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MathsProblemTest {

    @Test
    void solve1() {
        System.out.println( MathsProblem.solve1(12,20));
    }

    @Test
     void solve2() {
        System.out.println( MathsProblem.solve2(12,20));
    }

    @Test
    void solve3() {
        System.out.println(MathsProblem.solve3(5,2));
    }

    @Test
    void solve4() {
        int n =5;
        int r =3;
        MathsProblem.t = new int[n+1][r+1];
        ArrayUtil.fill2DArray(MathsProblem.t,-1);
        System.out.println(MathsProblem.solve4(5,3));
    }

    @Test
    void solve5() {
        System.out.println(MathsProblem.solve5());
    }

    @Test
    void solve7() {
        MathsProblem.solve7(176);
    }

    @Test
    void getPermutations() {
        List<String> results = new ArrayList<>();
        StringBuilder stringBuilder=new StringBuilder();
        MathsProblem.getPermutations("abc",stringBuilder,results);
        System.out.println(results);
    }

    @Test
    void testGetPermutations() {
        Map<Integer,Integer> map = new HashMap<>();

        int[] arr = {1,2,3};
        List<String> results = new ArrayList<>();
        MathsProblem.getPermutations(arr,0,0,arr.length-1,results);
        System.out.println(results);
    }

    @Test
    void solve8() {
        System.out.println(MathsProblem.solve8(77899));
    }

    @Test
    void solve9() {
        System.out.println(MathsProblem.solve9(32));
    }

    @Test
    void fractionToDecimal() {
        System.out.println(MathsProblem.fractionToDecimal(50,22));
    }

    @Test
    void addDecimal() {
     double result =    MathsProblem.addDecimal(.8631,.6849);
        System.out.println(result);
    }

    @Test
    void random() {
        MathsProblem.random(15);
    }
}
