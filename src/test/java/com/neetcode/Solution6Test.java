package com.neetcode;

import com.gyan.datastructure.tree.v2.bst.Node;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Solution6Test {

    @Test
    void solve() {
        Node root = new Node(10);
        Node n1 = new Node(5);
        Node n2 = new Node(15);
        Node n3 = new Node(2);
        Node n4 = new Node(6);
        Node n5 = new Node(1);
        Node n6 = new Node(13);
        Node n7 = new Node(22);
        Node n8 = new Node(14);
     root.right = n2;
     root.left = n1;
     n1.left = n3;
     n1.right = n4;
     n3.left = n5;
     n2.left = n6;
     n2.right = n7;
     n6.right = n8;
     Solution6.solve(root,12);
        System.out.println(Solution6.closet);
    }

    @Test
    void solve1() {
        Node root = new Node(10);
        Node n1 = new Node(5);
        Node n2 = new Node(15);
        Node n3 = new Node(2);
        Node n4 = new Node(6);
        Node n5 = new Node(1);
        Node n6 = new Node(13);
        Node n7 = new Node(22);
        Node n8 = new Node(14);
        root.right = n2;
        root.left = n1;
        n1.left = n3;
        n1.right = n4;
        n3.left = n5;
        n2.left = n6;
        n2.right = n7;
        n6.right = n8;
        int target=19;
        System.out.println(Solution6.solve1(root,target));
    }
}