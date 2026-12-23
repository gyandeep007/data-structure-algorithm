package com.gyan.java8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public class Java8Test {

    List<Integer> marks;
    @BeforeEach
    void setup(){
        marks  = new ArrayList<>();
        marks.add(55);
        marks.add(76);
        marks.add(24);
        marks.add(32);
        marks.add(10);
    }


    @Test
    void testFilter(){
        List<Integer> result = marks.stream().filter(mark -> mark > 50).collect(Collectors.toList());
        System.out.println(result);
    }
    @Test
    void testStream(){

        int result = marks.stream().reduce(BinaryOperator.maxBy(Comparator.comparingInt(a -> a))).get();
        System.out.println(result);
    }
}
