package com.gyan.datastructure.tree.v2.bst;

import com.gyan.datastructure.tree.v2.Tree;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void print() {
        Tree tree = new BinarySearchTree();
        tree.insert(20);
        tree.insert(4);
        tree.insert(90);
        tree.insert(25);
        tree.print();
        System.out.println();
        tree.delete(4);
        tree.print();
    }


    @Test
    void delete() {
        Tree tree = new BinarySearchTree();
        tree.insert(50);
        tree.insert(25);
        tree.insert(75);
        tree.insert(6);
        tree.insert(30);
        tree.insert(60);
        tree.insert(52);
        tree.insert(70);
        tree.print();
        System.out.println();
        tree.delete(50);
        tree.print();
    }
}
