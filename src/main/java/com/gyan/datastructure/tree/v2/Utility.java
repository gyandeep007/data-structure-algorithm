package com.gyan.datastructure.tree.v2;

import com.gyan.datastructure.tree.v2.bst.Node;

public class Utility {

    public static int height(Node root){
        if(root == null)
            return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }

    public static int getPredecessor(Node root) {
        Node current = root;
        while (current.right != null){
            current = current.right;
        }
        return current.data;

    }
    public static int getSuccessor(Node root) {
        Node current = root;
        while (current.left != null){
            current = current.left;
        }
        return current.data;

    }

    public static Node leftRotate(Node root){
        Node rightChild = root.right;
        root.right = rightChild.left;
        rightChild.left = root;
        root = rightChild;
        return root;
    }
    public static Node rightRotate(Node root){
        Node leftChild = root.left;
        root.left = leftChild.right;
        leftChild.right = root;
        root = leftChild;
        return root;
    }
}
