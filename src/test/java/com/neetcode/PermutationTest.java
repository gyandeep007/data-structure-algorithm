package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PermutationTest {

    @Test
    void solve() {
        int[] arr = {1,2,3};
        List<String> result = new ArrayList<>();
                Permutation.solve(arr,0,"",result);
        System.out.println(result);
    }
}
