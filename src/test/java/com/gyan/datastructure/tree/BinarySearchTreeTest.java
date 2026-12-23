package com.gyan.datastructure.tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void delete() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(20);
        bst.insert(15);
        bst.insert(30);
        bst.insert(10);
        bst.insert(17);
        bst.insert(2);
        bst.insert(12);
        bst.insert(16);
        bst.insert(19);

        BinaryTree.bfsIterativeLineByLine(bst.root);

        bst.delete(20);
        BinaryTree.bfsIterativeLineByLine(bst.root);

    }
}
