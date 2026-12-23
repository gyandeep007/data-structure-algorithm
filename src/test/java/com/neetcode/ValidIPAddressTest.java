package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ValidIPAddressTest {

    @Test
    void isValidPart() {
        System.out.println(ValidIPAddress.isValidPart("010"));
    }

    @Test
    void solve() {
        System.out.println(ValidIPAddress.solve("1921680"));
    }

    @Test
    void stringTest(){
        String str = "abc";
        System.out.println(str.substring(1,5));
    }

    @Test
    void testIsValidPart() {
        Set<List<Integer>> sets = new HashSet<>();
        List<Integer> l1 = Arrays.asList(3,4);
        List<Integer> l2 = Arrays.asList(4,3);
        sets.add(l1);
        sets.add(l2);
        System.out.println(sets);
    }
}
