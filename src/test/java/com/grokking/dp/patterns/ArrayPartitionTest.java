package com.grokking.dp.patterns;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayPartitionTest {

    @Test
    void kGroups() {
        int[] nums = {1,2,3,4};
        int k=3;
        ArrayPartition.kGroups(nums,k);
    }
}
