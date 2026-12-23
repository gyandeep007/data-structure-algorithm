package com.gyan.datastructure.tree.v1.binarytree;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;

class PreorderTraversalTest {

    @Test
    void solve8() {
        int[] arr = {1,2,4,-1,-1,5,-1,-1,3,-1,6,4,3};
        int n = arr.length;
        int i = 0;

        Node head = PreorderTraversal.solve8(arr,  n);
        BFSTraversal.solve3(head);
    }


    @Test
    void solve9() {
        int[] in = {40,20,50,10,30,80,70,90};
        int[] pre = {10,20,40,50,30,70,80,90};
        Node head = PreorderTraversal.solve9(in,pre,0,pre.length-1);
        System.out.println(head);
    }

    @Test
    void solve10() {
        Node root = createBinaryTree();
        int key = 60;
        List<Node> output = new ArrayList<>();
        PreorderTraversal.solve10(root,key,output);
        System.out.println(output);
    }




    Node createBinaryTree(){
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        Node node7 = new Node(70);
        Node node8 = new Node(80);
        node1.left = node2;
        node1.right = node3;
        node3.left = node4;
        node3.right = node5;
        node4.left = node6;
        node5.left = node7;
        node5.right = node8;
        return node1;
    }


    @Test
    void solve11() {
        Node root = createBinaryTree();
        int node1 = 60;
        int node2 = 80;
        Node lca = PreorderTraversal.solve11(root, node1, node2);
        System.out.println(lca.data);
    }

    @Test
    void solve10V1() {
        Node root = createBinaryTree();
        int key = 60;
        List<Node> output = new ArrayList<>();
        PreorderTraversal.solve10(root,key,output);
        System.out.println(output);
    }

    @Test
    void solve12() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        node1.left = node2;
        node1.right = node3;
        List<Integer> output = new ArrayList<>();
        PreorderTraversal.solve12(node1,output);
        System.out.println(output);
        int[] arr = new int[output.size()];
        int i=0;
        for (int element:output) {
            arr[i++] = element;
        }
        Node root = PreorderTraversal.solve8(arr, output.size());
        System.out.println(root);
    }

    @Test
    void solve13() {
        Node node1 = new Node(10);
        Node node2 = new Node(15);
        Node node3 = new Node(25);
        Node node4 = new Node(35);
        Node node5 = new Node(20);
        Node node6 = new Node(40);
        Node node7 = new Node(75);
        Node node8 = new Node(80);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node4.left = node6;
        node5.right = node7;
        node7.right = node8;
        TreeMap<Integer,Integer> map = new TreeMap<>();
        PreorderTraversal.solve13(node1,map,0);
        System.out.println(map);
    }

    @Test
    void solve14() {
        Node node1 = new Node(10);
        Node node2 = new Node(15);
        Node node3 = new Node(25);
        Node node4 = new Node(35);
        Node node5 = new Node(20);
        Node node6 = new Node(40);
        Node node7 = new Node(75);
        Node node8 = new Node(80);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node4.left = node6;
        node5.right = node7;
        node7.right = node8;
        TreeMap<Integer,List<Integer>> map = new TreeMap<>();
        PreorderTraversal.solve14(node1,0,map);
        System.out.println(map);
    }

    @Test
    void solve15() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        Node node7 = new Node(70);
        node1.left = node2;
        node1.right = node5;
        node2.left = node3;
        node2.right = node4;
        node5.left = node6;
        node5.right = node7;
        TreeMap<Integer,Integer> output = new TreeMap<>();
        PreorderTraversal.solve15(node1,0,output);
        System.out.println(output);
    }

    @Test
    void solve16() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        Node node7 = new Node(70);
        node1.left = node2;
        node1.right = node5;
        node2.left = node3;
        node2.right = node4;
        node5.left = node6;
        node5.right = node7;
        TreeMap<Integer,Integer> output = new TreeMap<>();
        PreorderTraversal.solve16(node1,0,output);
        System.out.println(output);
    }

    @Test
    void testSolve10V1() {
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
        node2.right = node4;
        node3.left = node5;
        node3.right = node6;
        node5.left = node7;
        node5.right = node8;
        List<Integer> output = new ArrayList<>();
        PreorderTraversal.solve10V1(node1,8,output);
        System.out.println(output);
    }
}
