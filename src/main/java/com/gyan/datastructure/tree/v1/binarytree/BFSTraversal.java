package com.gyan.datastructure.tree.v1.binarytree;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class BFSTraversal {
    //print level line by line
    public static void solve3(Node root){
        if(root==null)
            return;

        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (true) {
            int count = queue.size();
            if(count == 0)
                break;
            while (count>0) {
                Node current = queue.poll();
                count--;
                System.out.print(current.data + "\t");
                if (current.left != null)
                    queue.add(current.left);
                if (current.right != null)
                    queue.add(current.right);
            }
            System.out.println();
        }
    }

    //. breadth first search also called level order traversal
    //time complexity O(n2)
    public static void solve1(Node root){
        int height = PostorderTraversal.solve1(root);
        for (int i = 0; i <height ; i++) {
            PostorderTraversal.solve2(root,i);
            System.out.println();
        }
    }

    // bfs using queue
    // time complexity O(n)
    // space complexity O(n)
    public static void solve2(Node root){
        if(root == null)
            return;
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()){
            Node current = queue.poll();
            System.out.print(current.data+"\t");
            if(current.left!=null)
                queue.add(current.left);
            if(current.right != null)
                queue.add(current.right);
        }
    }
    //problem based on bfs  traversal
   //print left view of binary tree
   // iterative
   public static void solve5(Node root){
       if(root == null)
           return;

       Queue<Node> queue = new ArrayDeque<>();
       queue.add(root);

       while (!queue.isEmpty()){
           int count = queue.size();
           boolean print=true;
           while (count>0){
               Node current = queue.poll();
               count--;
               if(print){
                   System.out.println(current.data);
                   print=false;
               }
               if (current.left != null)
                   queue.add(current.left);
               if (current.right != null){
                   queue.add(current.right);

               }
           }
       }
   }

   //maximum width of binary tree
    public static int solve6(Node root){
        if (root == null)
            return 0;
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        int maxWidth = 0;
        while (true){
            int count = queue.size();
            maxWidth = Math.max(maxWidth,count);
            if(count == 0)
                break;
            while (count > 0){
                Node current = queue.poll();
                count--;
                if(current.left != null)
                    queue.add(current.left);
                if(current.right != null)
                    queue.add(current.right);
            }
        }
        return maxWidth;
    }

    //traverse binary tree in spiral form
    //each element going through queue and stack time complexity O(4n)
    public static void solve7(Node root){
        if(root == null)
            return;
        Queue<Node> queue = new ArrayDeque<>();
        ArrayDeque<Node> stack = new ArrayDeque<>();
        queue.add(root);
        int level=1;
        while (true){
            int count= queue.size();
            if(count == 0)
                break;
            while (count>0){
                Node current = queue.poll();
                count--;
                if(level % 2 == 0){
                    stack.push(current);
                }else {
                    System.out.print(current.data + "-->");
                }
                    if(current.left != null)
                        queue.add(current.left);
                    if(current.right!=null)
                        queue.add(current.right);

                }
            while (!stack.isEmpty()){
                System.out.print(stack.pop().data+"-->");
            }

            level++;
        }
    }

    //efficient solution spiral traversal
    public static void solve8(Node root){
        if(root == null)
            return;
        Stack<Node> stack1 = new Stack<>();
        Stack<Node> stack2 = new Stack<>();
        stack1.push(root);
        while (!stack1.isEmpty() || !stack2.isEmpty()){
            while (!stack1.isEmpty()){
                Node current = stack1.pop();
                System.out.print(current.data+"-->");
                if(current.left != null)
                    stack2.push(current.left);
                if(current.right != null)
                    stack2.push(current.right);
            }
            while (!stack2.isEmpty()){
                Node current = stack2.pop();
                System.out.print(current.data+"-->");
                if(current.right != null)
                    stack1.push(current.right);
                if(current.left != null)
                    stack1.push(current.left);
            }
        }
    }


}
