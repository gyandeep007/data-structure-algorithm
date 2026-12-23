package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UnderscorifyStringTest {

    @Test
    void getLocations() {
        String input="testthis is a testtest to see if testestest it works";
        String pattern = "test";
        List<List<Integer>> locations = UnderscorifyString.getLocations(input, pattern);
        System.out.println(locations);
        List<List<Integer>> x = UnderscorifyString.mergeLocation(locations);
        System.out.println(x);
        System.out.println(UnderscorifyString.underscorifiy(input,pattern));
    }
}
