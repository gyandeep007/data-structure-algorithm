package com.neetcode;

import org.junit.jupiter.api.Test;
import com.neetcode.MergeLinkedList.Node;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MergeLinkedListTest {

    @Test
    void solve() {
        Node node11 = new Node(2);
        Node node12 = new Node(6);
        Node node13 = new Node(7);
        Node node14 = new Node(8);
        node11.next=node12;
        node12.next=node13;
        node13.next=node14;

        Node node21 = new Node(1);
        Node node22 = new Node(3);
        Node node23 = new Node(4);
        Node node24 = new Node(5);
        Node node25 = new Node(9);
        Node node26 = new Node(10);
        node21.next=node22;
        node22.next=node23;
        node23.next=node24;
        node24.next=node25;
        node25.next=node26;

        Node root = MergeLinkedList.solve(node11,node21);

        System.out.println(root.data );


    }
}
