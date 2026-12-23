package com.google.competitive.array;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class SuffixProblemTest {

    @Test
    void allSuffixes() {
        String s = "abaab";
        String[] suffixes = SuffixProblem.allSuffixes(s);
        for (String suffix:suffixes)
            System.out.println(suffix);
        Arrays.sort(suffixes);
        for (String suffix:suffixes)
            System.out.println(suffix);
    }

    @Test
    void compareString() {
        System.out.println(SuffixProblem.compareString("abaab","ab"));
    }

    @Test
    void getBitMap() {
        SuffixProblem.getBitMap();
    }
}
