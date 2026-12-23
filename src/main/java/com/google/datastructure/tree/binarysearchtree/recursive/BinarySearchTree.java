package com.google.datastructure.tree.binarysearchtree.recursive;

import com.google.datastructure.tree.binarysearchtree.Node;

public class BinarySearchTree {

    private Node root;

    public BinarySearchTree() {
    }

    public BinarySearchTree(int data){
        root = new Node(data);
    }

    public void insert(int key){
       root = insert(root,key);
    }

    private Node insert(Node root, int key){
       if(root == null)
           return new Node(key);

       if(root.data < key)
            root.right=insert(root.right,key);
       else
            root.left = insert(root.left,key);
       return root;
    }

    public Node search(Node root, int key){
        if(root == null)
            return null;
        if(root.data == key)
            return root;
        if(root.data<key)
            return search(root.right,key);
        else
            return search(root.left,key);
    }


    public void delete(int key){
        root = delete( root,key);
    }

    private Node delete(Node root, int key){
      if(root == null)
          return null;
      if(root.data < key)
          root.right = delete(root.right ,key);
      else if(root.data > key)
          root.left = delete(root.left,key);
      else
          if(root.left == null)
              return root.right;
          else if(root.right == null)
              return root.left;
          else {
              root.data = getPredecessor(root);
              root.left= delete(root.left,root.data);
          }
          return root;
    }

    public int getPredecessor(Node root){
        Node current = root.left;
        while (current.right!= null){
            current = current.right;
        }
        return current.data;
    }
    public int getSuccessor(Node root){
        Node current = root.right;
        while (current.left!= null){
            current = current.left;
        }
        return current.data;
    }

    public void print(){
       inorder(root);
    }

    public static void inorder(Node root){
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
