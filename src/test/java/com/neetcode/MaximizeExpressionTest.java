package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MaximizeExpressionTest {

    @Test
    void solve() {
        int[] arr = {3,6,1,-3,2,7};
        System.out.println(MaximizeExpression.solve(arr));
    }

    @Test
    void listCapacityTest(){
        List<Integer> list = new ArrayList<>(5);
        list.set(2,56);
    }
}
