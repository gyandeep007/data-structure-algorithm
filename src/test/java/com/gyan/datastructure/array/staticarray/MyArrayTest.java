package com.gyan.datastructure.array.staticarray;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyArrayTest {

    @Test
    void deleteFromLast() {
        MyArray array = new MyArray(5);
        array.insertAtLast(10);
        array.insertAtLast(20);
        array.insertAtLast(30);
        array.insertAtLast(40);
        System.out.println("\nelement in array:"+array.getCount());
        array.print();
        System.out.println("\nDeleted element:"+array.deleteFromLast());
        array.print();
        System.out.println("\nelement in array:"+array.getCount());

    }
}
