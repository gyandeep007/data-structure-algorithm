package com.google.datastructure.tree.binarytree;


import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


class ProblemTest {

    @Test
    void makeTree() {
        int[] inorder  = {4, 2, 5, 1, 6, 3};
        int[] preorder = {1, 2, 4, 5, 3, 6};
        Node root = Problem.makeTree(inorder,preorder,0,inorder.length-1);
        System.out.println(root);
    }

    @Test
    void testMakeTree() {
    }

    @Test
    void solve22() {
        Node node1= new Node(20);
        Node node2= new Node(8);
        Node node3= new Node(22);
        Node node4= new Node(4);
        Node node5= new Node(12);
        Node node6= new Node(10);
        Node node7= new Node(14);
        node1.left = node2;
        node1.right = node3;
        node2.left=node4;
        node2.right = node5;
        node5.left=node6;
        node5.right=node7;

        List<Integer> list = Problem.solve22(node1, 8, 2);
        System.out.println(list);
    }

    @Test
    void findAncestors() {

        Node node3 = new Node(3);
        Node node5 = new Node(5);
        Node node1 = new Node(1);
        Node node6 = new Node(6);
        Node node2 = new Node(2);
        Node node0 = new Node(0);
        Node node8 = new Node(8);
        Node node7 = new Node(7);
        Node node4 = new Node(4);
        node3.left=node5;
        node3.right=node1;
        node5.left=node6;
        node5.right=node2;
        node1.left=node0;
        node1.right=node8;
        node2.left=node7;
        node2.right=node4;
        List<Integer> ancestors=new ArrayList<>();
        boolean found = Problem.findAncestors(node3, 4,ancestors);
     if(found)
         System.out.println(ancestors);
    }

    @Test
    void solve23() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        node1.left=node4;
        node1.right=node2;
        node4.left=node6;
        node4.right=node5;
        node2.right=node3;
        StringBuilder sb = new StringBuilder();
        Problem.solve23(node1,sb);
        System.out.println(sb);

    }
}
