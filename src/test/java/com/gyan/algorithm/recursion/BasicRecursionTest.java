package com.gyan.algorithm.recursion;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

import static com.gyan.algorithm.recursion.BasicRecursion.*;

class BasicRecursionTest {

    @Test
    void solve11C1() {
     Node root =   createBinaryTree();
        int actual = BasicRecursion.solve11(root);
        System.out.println("Height of binary tree:"+actual);
    }
    @Test
    void solve11C2() {
        Node root =   new Node(1);
        root.left = new Node(2);
        int actual = BasicRecursion.solve11(root);
        System.out.println("Height of binary tree:"+actual);
    }

    @Test
    void sort() {
        //int[] arr ={10,22,8,35,27};
        int[] arr = {3,2,1};
        BasicRecursion.sort(arr, arr.length-1);
        ArrayUtil.printArray(arr);
    }

    @Test
    void sortV1() {
        int[] arr ={10,22,8,35,27};
      //  int[] arr = {3,2,1};
        int start=1;
        int end = 3;
        BasicRecursion.sort(arr, start,end);
        ArrayUtil.printArray(arr);
    }

    @Test
    void stackMiddleDelete() {
        Stack<Integer> stack = new Stack<>();
        for (int i = 1; i <=5 ; i++) {
            stack.push(i);
        }
        System.out.println("Stack content:"+stack);
        BasicRecursion.stackMiddleDelete(stack,3);
        System.out.println("Stack content after deletion:"+stack);

    }

    @Test
    void towerOfHanoi() {
        BasicRecursion.towerOfHanoi('s','h','d',3);
    }

    @Test
    void testSort() {
    }

    @Test
    void solve11() {
        System.out.println(BasicRecursion.solve11(9987));
    }

    @Test
    void solve12() {
        System.out.println(BasicRecursion.solve12(5,2,5,1));
        System.out.println(BasicRecursion.solve12(5,2,4,6));
        System.out.println(BasicRecursion.solve12(9,2,2,2));
        System.out.println(BasicRecursion.solve12(23,11,9,12));
    }

    @Test
    void solve13() {
        List<String> output = new ArrayList<>();
        BasicRecursion.solve13("abc",3,"",output);
        System.out.println(output);
    }
}
