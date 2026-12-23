package com.grokking.dp.patterns;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class SubArrayStringTest {

    @Test
    void subString() {
        String str = "abc";
        SubArrayString.subString(str);
    }

    @Test
    void generateSubsetMethod1(){
        SubArrayString.generateSubsetMethod1("abc");
    }

    @Test
    void generateSubsetMethod2() {
        SubArrayString.generateSubsetMethod2("abc");
    }
    @Test
    void arrayTest(){
        int[] arr = {1,3,2,5,4};

    }
}
