package com.gyan.datastructure.tree.v1.binarytree;

import org.junit.jupiter.api.Test;

class AlgorithmTest {

    @Test
    void solve1() {
        Node root = createBinaryTree();
        BFSTraversal.solve1(root);
    }

    Node createBinaryTree(){
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(8);
        Node node5 = new Node(7);
        Node node6 = new Node(6);
        Node node7 = new Node(9);
        Node node8 = new Node(15);
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node2.right=node5;
        node3.right=node6;
        node5.left=node7;
        node5.right=node8;
        return node1;


    }
    Node createBinaryTree1(){
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);

        node1.left=node2;
        node1.right=node3;
        node3.right=node5;
        node3.left=node4;
        return node1;


    }

    @Test
    void solve2() {
        Node root = createBinaryTree();
        BFSTraversal.solve2(root);
    }

    @Test
    void solve3() {
        Node root = createBinaryTree();
        BFSTraversal.solve3(root);
    }

    @Test
    void solve4() {
        Node root = createBinaryTree();
        InorderTraversal.solve4(root);
    }

    @Test
    void solve5() {
        Node root = createBinaryTree();
        InorderTraversal.solve5(root);
    }

    @Test
    void solve8() {
        Node root = createBinaryTree();
        PostorderTraversal.solve8(root);
    }

    @Test
    void solve9() {
        Node root = createBinaryTree1();
        PostorderTraversal.solve9(root);
    }

    @Test
    void solve10() {
        Node root = createBinaryTree1();
        PostorderTraversal.solve10(root);
    }
}
