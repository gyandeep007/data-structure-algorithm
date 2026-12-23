package com.gyan.datastructure.tree.v1.binarysearchtree;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void checkDuplicate(){
        Set<Integer> list = new HashSet<>();
        list.add(5);
        list.add(10);
        list.add(null);
        list.add(7);
        System.out.println(list);

    }
}
