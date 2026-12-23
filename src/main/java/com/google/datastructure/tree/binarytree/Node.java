package com.google.datastructure.tree.binarytree;

public class Node {
    public int data;
    public Node left;
    public Node right;
    public Node random;

    public Node(int data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Node{" +
                "data=" + data +
                '}';
    }
}
