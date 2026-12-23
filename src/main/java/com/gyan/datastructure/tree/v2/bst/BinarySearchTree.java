package com.gyan.datastructure.tree.v2.bst;

import com.gyan.datastructure.tree.v2.Tree;
import com.gyan.datastructure.tree.v2.Utility;

public class BinarySearchTree implements Tree {
    Node root;

    @Override
    public void insert(int key) {
      root = insert(root,key);
    }

    public Node insert(Node root,int key){
        if(root == null)
            return new Node(key);
        if(key < root.data)
            root.left = insert(root.left,key);
        if(key > root.data)
            root.right = insert(root.right,key);

        return root;
    }

    public void insertIterative(int key) {
        if (root == null){
            this.root = new Node(key);
        return;
    }
        Node current = root;
    Node parent = null;

        while(current != null){
            parent = current;
            if(key < current.data){
                current = current.left;
            }else{
                current = current.right;
            }
        }
        if(key < parent.data){
            parent.left = new Node(key);
        }else {
            parent.right = new Node(key);
        }
    }

    @Override
    public void delete(int key) {
         root=delete(root,key);

    }

    public Node delete(Node root,int key){
        if(root == null)
            return null;
        if(key < root.data)
            root.left = delete(root.left,key);
        else if (key > root.data)
            root.right = delete(root.right,key);
        else{
            if(root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;
            else
                root.data = Utility.getPredecessor(root.left);
                root.left = delete(root.left, root.data);
        }
        return root;

    }
    @Override
    public boolean search(int key) {
        return search(root,key);
    }

    public boolean search(Node root,int key){
        if(root == null)
            return false;
        if(key == root.data)
            return true;
        else if (key < root.data)
            return search(root.left,key);
        else
            return search(root.right,key);
    }

    @Override
    public void print() {
          Node current = root;
          print(current);

    }

    public static void print(Node root){
        if(root != null){
            print(root.left);
            System.out.print(root.data+"\t");
            print(root.right);
        }

    }
}
