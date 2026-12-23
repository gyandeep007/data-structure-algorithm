package com.neetcode;

import org.junit.jupiter.api.Test;

import com.neetcode.AddNumber.Node;

class AddNumberTest {

    @Test
    void solve() {
        Node node11  = new Node(2);
        Node node12  = new Node(4);
        Node node13  = new Node(7);
        Node node14  = new Node(1);
        node11.next = node12;
        node12.next = node13;
        node13.next = node14;

        Node node21 = new Node(9);
        Node node22 = new Node(4);
        Node node23 = new Node(5);
        node21.next = node22;
        node22.next = node23;
        Node result = AddNumber.solve(node11,node21);
        System.out.println(result);
    }
}
