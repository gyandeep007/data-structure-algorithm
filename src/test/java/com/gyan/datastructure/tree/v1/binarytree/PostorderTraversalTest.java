package com.gyan.datastructure.tree.v1.binarytree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PostorderTraversalTest {

    @Test
    void solve13() {
        Node root = createTree2();
        System.out.println(PostorderTraversal.solve13(root));
    }

    @Test
    void solve14() {
        Node root = createTree1();
        System.out.println(PostorderTraversal.solve14(root));
    }


    Node createTree1(){
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node3.right = node6;
        return node1;
    }

    Node createTree2() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        node1.left = node2;
        node1.right = node3;
        node2.left =node4;
        node2.right =node5;
    return node1;
    }
    Node createTree3() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);
        node1.left = node2;
        node1.right = node3;
        node3.left =node4;
        node3.right =node7;
        node4.left = node5;
        node5.left = node6;
        node7.right = node8;
        node8.right = node9;

        return node1;
    }

    @Test
    void testSolve13() {
        Node root = createTree3();
        System.out.println(PostorderTraversal.solve13(root));
    }

    @Test
    void diameter() {
        Node root = createTree3();
        System.out.println(PostorderTraversal.diameter(root).diameter);
    }

    @Test
    void checkBalance() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        node1.left=node2;
        node1.right =node3;
        node2.left = node4;
        node2.right = node5;
        node3.right = node6;
        node6.left = node7;

        System.out.println(PostorderTraversal.checkBalance(node1));
    }

    @Test
    void testCheckBalance() {

    }

    @Test
    void checkBalanceV1() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        node1.left=node2;
        node1.right =node3;
        node2.left = node4;
        node2.right = node5;
        node3.right = node6;
        node6.left = node7;

        System.out.println(PostorderTraversal.checkBalanceV1(node1).balanced);
    }

    @Test
    void solve15() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);
        Node node10 = new Node(10);
        Node node11 = new Node(11);
        Node node12 = new Node(12);
        node1.left=node2;
        node1.right =node3;
        node2.left = node4;
        node2.right = node5;
        node3.left = node6;
        node3.right = node7;
        node4.left = node8;
        node4.right = node9;
        node5.left = node10;
        node5.right = node11;
        node6.left = node12;

        System.out.println(PostorderTraversal.solve15(node1));
    }

    @Test
    void countSum() {
        Node node1 = new Node(7);
        Node node2 = new Node(3);
        Node node3 = new Node(2);
        Node node4 = new Node(2);
        Node node5 = new Node(6);
        Node node6 = new Node(11);
        node1.left = node2;
        node1.right = node3;
        node2.left=node4;
        node2.right = node5;
        node3.right=node6;
        int i = PostorderTraversal.countSum(node1, 11);
        System.out.println(i);
    }

    @Test
    void countSum1() {
        Node node1 = new Node(7);
        Node node2 = new Node(3);
        Node node3 = new Node(2);
        Node node4 = new Node(2);
        Node node5 = new Node(6);
        Node node6 = new Node(11);
        node1.left = node2;
        node1.right = node3;
        node2.left=node4;
        node2.right = node5;
        node3.right=node6;
        int i = PostorderTraversal.countSum1(node1, 11).getKey();
        System.out.println(i);
    }

    @Test
    void solve16() {
       Node node1 = new Node(1);
       Node node2 = new Node(2);
       Node node3 = new Node(3);
       Node node4 = new Node(4);
       Node node5 = new Node(5);
       Node node6 = new Node(6);
       Node node7 = new Node(7);
       Node node8 = new Node(8);
       node1.left = node2;
       node1.right = node3;
       node2.left = node4;
       node2.right = node6;
       node3.right = node5;
       node6.left = node8;
       node6.right = node7;
        int i = PostorderTraversal.solve16(node1);
        System.out.println(i);
    }

    @Test
    void solve16V1() {
        PostorderTraversal.LisNode node1 = new PostorderTraversal.LisNode(1);
        PostorderTraversal.LisNode node2 = new PostorderTraversal.LisNode(2);
        PostorderTraversal.LisNode node3 = new PostorderTraversal.LisNode(3);
        PostorderTraversal.LisNode node4 = new PostorderTraversal.LisNode(4);
        PostorderTraversal.LisNode node5 = new PostorderTraversal.LisNode(5);
        PostorderTraversal.LisNode node6 = new PostorderTraversal.LisNode(6);
        PostorderTraversal.LisNode node7 = new PostorderTraversal.LisNode(7);
        PostorderTraversal.LisNode node8 = new PostorderTraversal.LisNode(8);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node6;
        node3.right = node5;
        node6.left = node8;
        node6.right = node7;
        int i = PostorderTraversal.solve16V1(node1);
        System.out.println(i);
    }

    @Test
    void copySpecialBinaryTree() { Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        root.left.left.random = root.right;
        root.left.right.random = root;
        root.right.left.random = root.left.left;
        root.random = root.left;

        System.out.println("Preorder traversal of the original tree:");
        PostorderTraversal.preorder(root);

        Node clone = PostorderTraversal.copySpecialBinaryTree(root);

        System.out.println("\nPreorder traversal of the cloned tree:");
        PostorderTraversal.preorder(clone);

    }
}
