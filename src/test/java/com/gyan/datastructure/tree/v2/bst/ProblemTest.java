package com.gyan.datastructure.tree.v2.bst;

import com.gyan.datastructure.tree.BinaryTree;
import com.gyan.datastructure.tree.v1.binarytree.InorderTraversal;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void makeBST() {
    int[] arr = {1,2,4,5,6,7,8,9};
    Node root = Problem.makeBST(arr,0,arr.length-1);
    BinarySearchTree.print(root);
    }

    @Test
    void solve1() {
        Node node1 = new Node(4);
        Node node2 = new Node(2);
        Node node3 = new Node(6);
        Node node4 = new Node(1);
        Node node5 = new Node(3);
        Node node6 = new Node(5);
        Node node7 = new Node(7);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node3.left = node6;
        node3.right = node7;

        List<Integer> output = new ArrayList<>();
        Problem.solve1(node1,output);
        System.out.println(output);
    }

    @Test
    void kthSmallest() {
        Node node1 = new Node(4);
        Node node2 = new Node(2);
        Node node3 = new Node(6);
        Node node4 = new Node(1);
        Node node5 = new Node(3);
        Node node6 = new Node(5);
        Node node7 = new Node(7);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node3.left = node6;
        node3.right = node7;
        int k = 3;
        int smallest = Problem.kthSmallest(node1,k);
        System.out.println(smallest);
    }

//    @Test
//    void kthSmallestV1() {
//        Node node1 = new Node(4);
//        Node node2 = new Node(2);
//        Node node3 = new Node(6);
//        Node node4 = new Node(1);
//        Node node5 = new Node(3);
//        Node node6 = new Node(5);
//        Node node7 = new Node(7);
//        node1.left = node2;
//        node1.right = node3;
//        node2.left = node4;
//        node2.right = node5;
//        node3.left = node6;
//        node3.right = node7;
//        int smallest = Problem.kthSmallestV1(node1,4);
//        System.out.println(smallest);
//    }

    @Test
    void solve2() {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(10);
        bst.insert(5);
        bst.insert(2);
        bst.insert(1);
        bst.insert(6);
        bst.insert(15);
        bst.insert(13);
        bst.insert(22);
        bst.insert(14);
        System.out.println(Problem.solve2(bst.root,9).data);
    }

    @Test
    void solve2V1() {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(10);
        bst.insert(5);
        bst.insert(2);
        bst.insert(1);
        bst.insert(6);
        bst.insert(15);
        bst.insert(13);
        bst.insert(22);
        bst.insert(14);
        int[] result = {Integer.MAX_VALUE,Integer.MIN_VALUE};
        Problem.solve2V1(bst.root,12,result);
        System.out.println(result[1]);
    }

    @Test
    void solve2V2() {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(10);
        bst.insert(5);
        bst.insert(2);
        bst.insert(1);
        bst.insert(6);
        bst.insert(15);
        bst.insert(13);
        bst.insert(22);
        bst.insert(14);
        int closetValue = Problem.solve2V2(bst.root, 12, Integer.MAX_VALUE);
        System.out.println(closetValue);
    }

    @Test
    void solve3() {
        Node node15 = new Node(15);
        Node node5 = new Node(5);
        Node node20 = new Node(20);
        Node node2 = new Node(2);
        Node node51 = new Node(5);
        Node node17 = new Node(17);
        Node node22 = new Node(22);
        Node node1 = new Node(1);
        Node node3 = new Node(3);
        node15.left = node5;
        node5.left=node2;
        node2.left = node1;
        node2.right = node3;
        node5.right = node51;
        node15.right = node20;
        node20.left = node17;
        node20.right = node22;
        int[] count={0};
        int largest = Problem.solve3(node15, 9, count);
        System.out.println(largest);
    }

    @Test
    void kthSmallestV2() {
        Node node15 = new Node(15);
        Node node5 = new Node(5);
        Node node20 = new Node(20);
        Node node2 = new Node(2);
        Node node51 = new Node(5);
        Node node17 = new Node(17);
        Node node22 = new Node(22);
        Node node1 = new Node(1);
        Node node3 = new Node(3);
        node15.left = node5;
        node5.left=node2;
        node2.left = node1;
        node2.right = node3;
        node5.right = node51;
        node15.right = node20;
        node20.left = node17;
        node20.right = node22;
        int smallest = Problem.kthSmallestV2(node15,2);
        System.out.println(smallest);
    }

    @Test
    void sameBst() {
        int[] root1 = {10,15,8,12,94,81,5,2,11};
        int[] root2 = {10,8,5,15,2,24,11,94,81};
        System.out.println(Problem.sameBst(root1,root2));
    }
}
