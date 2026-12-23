package com.gyan.datastructure.tree.v2.avl;

import com.gyan.datastructure.tree.v2.Tree;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AvlTreeTest {

    @Test
    void insert() {
        Tree tree = new AvlTree();
        tree.insert(5);
        tree.print();
    }
}
