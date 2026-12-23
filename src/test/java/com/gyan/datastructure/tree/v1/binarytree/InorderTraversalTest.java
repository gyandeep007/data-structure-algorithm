package com.gyan.datastructure.tree.v1.binarytree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InorderTraversalTest {

    @Test
    void solve6() {
        Node root = createBST1();
        Node head = InorderTraversal.solve6(root);
        Node current = head;
        while (current!= null) {
            System.out.println(current.data);
            current = current.right;
        }
    }

    Node createBST1(){
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        node1.left=node2;
        node1.right =node3;
        node3.left = node4;
        node3.right = node5;
//        node3.left = node6;
//        node3.right = node7;
        return node1;
    }
}
