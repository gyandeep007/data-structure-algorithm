package com.gyan.datastructure.tree.v1.avl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AvlTreeTest {

    @Test
    void insert() {
        AvlTree avlTree = new AvlTree();
        avlTree.insert(5);
        avlTree.insert(10);
        avlTree.insert(15);
        avlTree.insert(25);
      avlTree.print();
      avlTree.delete(5);
      avlTree.print();
    }
}
