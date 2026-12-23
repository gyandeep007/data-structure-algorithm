package com.google.datastructure.arrays.dynamic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GArrayListTest {

    @Test
    void add() {
        GArrayList list = new GArrayList(3);
        list.add(1);
        list.add(2);
        list.add(3);
        list.print();
        list.add(4);
        list.print();
        list.add(5);
        list.add(6);
        list.print();
        list.add(7);
        list.print();

    }

    @Test
    void delete() {
        GArrayList list = new GArrayList(3);
        list.add(1);
        list.add(2);
        list.add(3);
        list.print();



    }
}
