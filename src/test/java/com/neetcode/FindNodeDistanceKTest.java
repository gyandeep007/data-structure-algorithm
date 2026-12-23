package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import com.neetcode.FindNodeDistanceK.Node;
class FindNodeDistanceKTest {

    @Test
    void findNodes() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node2.right=node5;
        node3.right=node6;
        node6.left=node7;
        node6.right=node8;

        System.out.println(FindNodeDistanceK.findNodes(node1,2,3));
    }
}
