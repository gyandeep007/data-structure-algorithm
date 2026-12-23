package com.gyan.datastructure.tree.v2.avl;

import com.gyan.datastructure.tree.v2.Tree;
import com.gyan.datastructure.tree.v2.Utility;

public class AvlTree implements Tree {
    private Node root;
    @Override
    public void insert(int key) {
       root = insert(root,key);
    }

    private Node insert(Node node, int key) {
        if(node == null)
            return new Node(key);
        if(key < node.data)
            node.left = insert(node.left,key);
        else if(key > root.data)
            node.right = insert(node.right,key);
        node.height = 1+Math.max(height(node.left),height(node.right));
        node = fixInsertViolation(node,key);
        return node;
    }

    private Node fixInsertViolation(Node node, int key) {
        int balanceFactor = getBalanceFactor(node);
        //right heavy situation
        if(balanceFactor < -1){
            if(key < node.right.data){
                node.right = leftRotation(node.right);
            }
            node = leftRotation(node);
        }
        if(balanceFactor > 1){
            if(key > node.left.data){
                node.left = leftRotation(node.left);
            }
            node = rightRotation(node);
        }
        return node;
    }

    @Override
    public void delete(int key) {
        root = delete(root,key);

    }

    private Node delete(Node node, int key) {
        if(node == null)
            return node;
        if(key < node.data)
            node.left = delete(node.left,key);
        else if(key > node.data)
            node.right = delete(node.right,key);
        else
        {
            if(node.left == null)
                return node.right;
            else if(node.right == null)
                return node.left;
            else{
                node.data = getPredecessor(node);
                node.left = delete(node.left,node.data);
            }
        }
        node.height = 1+Math.max(height(node.left),height(node.right));
        return fixDeleteViolation(node);
    }

    private Node fixDeleteViolation(Node node) {
        int balanceFactor = getBalanceFactor(node);
        if(balanceFactor>1){
            if(getBalanceFactor(node.left)<0)
                node.left = leftRotation(node.left);
            rightRotation(node);
        }else if(balanceFactor<-1){
            if(getBalanceFactor(node.right)>0){
              node.right=  rightRotation(node.right);
            }
            node = leftRotation(node);
        }
        return node;
    }

    private int getPredecessor(Node node){
        Node current  = node;
        while (current.right!=null)
            current=current.right;
        return current.data;
    }

    @Override
    public boolean search(int key) {
        return false;
    }
    private Node rightRotation(Node node){
        System.out.println("rotating right...");
        Node leftChild = node.left;
        node.left = leftChild.right;
        leftChild.right = node;
        node = leftChild;
        leftChild.height = 1 + Math.max(height(leftChild.left),height(leftChild.right));
        node.height = 1+  Math.max(height(node.left),height(node.right));
        return node;

    }

    private Node leftRotation(Node node){
        Node rightChild = node.right;
        node.right = rightChild.left;
        rightChild.left = node;
        rightChild.height = 1+ Math.max(height(rightChild.left),height(rightChild.right));
        node.height = 1+ Math.max(height(node.left),height(node.right));
        return rightChild;
    }
    private int height(Node node){
        if(node == null)
            return -1;
        return node.height;
    }
    private int getBalanceFactor(Node node){
        if(node == null)
            return 0;
        return height(node.left) - height(node.right);
    }

    @Override
    public void print() {
       inorder(root);
    }

    private void inorder(Node root) {
        if(root != null){
            inorder(root.left);
            System.out.print(root.data+"\t");
            inorder(root.right);
        }
    }
}
