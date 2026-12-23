package com.gyan.datastructure.tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

    TreeNode<Integer> root;
    @BeforeEach
    void setup(){
        TreeNode<Integer> node1 = new TreeNode<>(1);
        TreeNode<Integer> node2 = new TreeNode<>(2);
        TreeNode<Integer> node3 = new TreeNode<>(3);
        TreeNode<Integer> node4 = new TreeNode<>(4);
        TreeNode<Integer> node5 = new TreeNode<>(5);
        TreeNode<Integer> node6 = new TreeNode<>(6);
        TreeNode<Integer> node7 = new TreeNode<>(7);
        TreeNode<Integer> node8 = new TreeNode<>(8);
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node3.left=node5;
        node3.right=node6;
        node5.left=node7;
        node5.right=node8;
        root=node1;

    }
    @Test
    void preOrder() {
        BinaryTree.inOrder(root);
    }

    @Test
    void postOrder1() {
        BinaryTree.postOrder1(root);
    }

    @Test
    void postorder2() {
        TreeNode<Integer> node1 = new TreeNode<>(1);
        TreeNode<Integer> node2 = new TreeNode<>(2);
        TreeNode<Integer> node3 = new TreeNode<>(3);
        TreeNode<Integer> node6 = new TreeNode<>(6);
        node1.left=node2;
        node1.right=node3;
        root = node1;
        node3.right = node6;


    }
}
