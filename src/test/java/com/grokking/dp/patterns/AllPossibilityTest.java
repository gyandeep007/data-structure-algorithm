package com.grokking.dp.patterns;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class AllPossibilityTest {

    @Test
    void minStickers() {
        String[] stickers = {"these","guess","about","garden","him"};
        String target = "atomher";

        System.out.println(AllPossibility.minStickers(stickers,target));
    }

    @Test
    void minStickersT2() {
        String[] stickers = {"with","example","science"};
        String target = "thehat";
        System.out.println(AllPossibility.minStickers(stickers,target));
    }

    @Test
    void arraySortTest(){
        int[] arr = {1,3,2,5,4};

    }
}
