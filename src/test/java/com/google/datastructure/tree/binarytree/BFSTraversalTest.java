package com.google.datastructure.tree.binarytree;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BFSTraversalTest {

    @Test
    void solve9() {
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
        node4.right=node6;
        node3.right=node5;
        node5.left=node7;
        node7.right=node8;

        Map<Integer, List<Node>> integerListMap = BFSTraversal.solve9(node1);
        System.out.println(integerListMap);
    }
}
