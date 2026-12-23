package com.google.datastructure.tree.binarytree;

import com.gyan.datastructure.tree.v1.binarytree.Node;

import java.util.ArrayDeque;

public class InorderTraversal {
    private static Node prev;
    //2. inorder iterative
    public static void solve5(Node root){
        Node current = root;
        ArrayDeque<Node> stack = new ArrayDeque<>();

        while (!stack.isEmpty() || current != null){
            if(current != null){
                stack.push(current);
                current = current.left;
            }else{
                current = stack.pop();
                System.out.print(current.data+"-->");
                current = current.right;
            }
        }
    }

    //depth first search
    //1. inorder recursive
    public static void solve4(Node root){
        if(root == null)
            return;
        solve4(root.left);
        System.out.print(root.data+"-->");
        solve4(root.right);
    }

    //convert given binary tree to doubly linked list
    public static Node solve6(Node root){
        if(root == null)
            return null;
       Node head = solve6(root.left);
       if(prev == null)
           head = root;
       else{
           prev.right = root;
           root.left = prev;
       }
       prev = root;
       solve6(root.right);
       return head;
    }
}
