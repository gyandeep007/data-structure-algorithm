package com.gyan.datastructure.tree.v1.binarysearchtree;

import com.gyan.datastructure.tree.v1.binarysearchtree.iterative.BinarySearchTree;
import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve1() {
        BinarySearchTree tree = new BinarySearchTree(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
        tree.insert(55);
        tree.insert(65);
      Node floor=  Problem.solve1(tree.getRoot(),58);
        System.out.println(floor == null?null:floor.data);
    }


    @Test
    void solve6() {
        System.out.println(Problem.solve6(4));
    }

    @Test
    void solve7() {
        ArrayUtil.fill1DArray(Problem.t,-1);
        System.out.println(Problem.solve7(4));
    }

    @Test
    void solve8() {
        System.out.println(Problem.solve8(4));
    }

    @Test
    void solve9() {
        int[] arr = {2,8,30,15,25,12};
        Problem.solve9(arr,arr.length);
    }
}
