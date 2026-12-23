package com.neetcode;

import org.junit.jupiter.api.Test;
import com.neetcode.LinkedListProblem.Node;



class LinkedListProblemTest {

    @Test
    void rearrange() {
        Node node1 = new Node(3);
        Node node2 = new Node(0);
        Node node3 = new Node(5);
        Node node4 = new Node(2);
        Node node5 = new Node(1);
        Node node6 = new Node(4);

        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node6;

        LinkedListProblem.rearrange(node1,3);
    }
}
