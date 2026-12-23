package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DiskStackingTest {

    @Test
    void solve() {
        int[][] disks = {
                {2,2,1},
                {2,1,2},
                {3,2,3},
                {2,3,4},
                {4,4,5},
                {2,3,8}

        };
        List<int[]> result =  DiskStacking.solve(disks);
        for (int[] element : result){
            System.out.println("["+element[0]+","+element[1]+","+element[2]+"]");
        }
    }
}
