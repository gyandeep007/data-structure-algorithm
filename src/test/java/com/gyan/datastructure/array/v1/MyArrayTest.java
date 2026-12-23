package com.gyan.datastructure.array.v1;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import static org.junit.jupiter.api.Assertions.*;

class MyArrayTest {

    @Test
    void addArray(){
        MyArray<Integer> myArray = new MyArray<>(Integer.class);
        myArray.addLast(10);
        myArray.addLast(20);
        myArray.addLast(13);
        myArray.addLast(18);
        myArray.addLast(30);
        myArray.addLast(40);
        myArray.addLast(15);
        myArray.addLast(11);
        myArray.print();
        myArray.removeFirst();
        System.out.println();
        myArray.print();
    }

    @Test
    void playArray(){
        int[] a = new int[5];
        Arrays.setAll(a, k->3);
        for (int num:a){
            System.out.print(num+"\t");
        }
    }
}
