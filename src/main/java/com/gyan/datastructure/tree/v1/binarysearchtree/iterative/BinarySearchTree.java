package com.gyan.datastructure.tree.v1.binarysearchtree.iterative;

import com.gyan.datastructure.tree.v1.binarysearchtree.Node;

public class BinarySearchTree {
    private Node root;

    public BinarySearchTree(){}

    public BinarySearchTree(int key){
        root = new Node(key);
    }

    public void insert(int key){
        if(root == null) {
            root = new Node(key);
            return;
        }
        Node current = root;
        Node parent = null;
        while (current != null){
            parent = current;
            if(current.data < key){
                current = current.right;
            }else if(current.data > key){
                current = current.left;
            }else{
                return;
            }
        }
        if(parent.data < key)
            parent.right = new Node(key);
        else
            parent.left = new Node(key);
    }

    public void print(){
        inorder(root);
    }

    public void inorder(Node root){
        if(root == null)
            return;
        inorder(root.left);
        System.out.print(root.data+"\t");
        inorder(root.right);
    }

    public Node getRoot(){
        return root;
    }
}
