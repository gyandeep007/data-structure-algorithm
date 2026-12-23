package com.gyan.datastructure.tree.v1.binarysearchtree.recursive;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void insert() {
        BinarySearchTree tree = new BinarySearchTree(15);
        tree.insert(5);
        tree.insert(20);
        tree.insert(3);
        tree.print();
    }

    @Test
    void delete() {
        BinarySearchTree tree = new BinarySearchTree(15);
        tree.insert(5);
        tree.insert(20);
        tree.insert(3);
        tree.insert(6);
        tree.print();
        tree.delete(5);
        System.out.println();
        tree.print();
    }
}
