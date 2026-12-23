package com.gyan.datastructure.tree;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BinaryTree<T extends Comparable> {

    private TreeNode<T> root;

    public BinaryTree(T data) {
        this.root = new TreeNode<>(data);
    }

    public void print(){
        System.out.println(root.getData());
    }
    // Tree Traversal are of two types:
    // 1. Breadth First Traversal(Level Order Traversal
    // 2. Depth First Traversal ( PreOrder , Inorder and PostOrder)

    // 1. Breadth First Traversal (Level Order Traversal Iterative)
    public static void bfs(TreeNode<Integer> root){
        if(root == null){
            System.out.println("tree is empty");
            return;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()){
            TreeNode<Integer> current = queue.poll();
            System.out.println(current.getData());
            if(current.getLeft() != null){
                queue.add(current.getLeft());
            }
            if(current.getRight() != null){
                queue.add(current.getRight());
            }
        }

    }
    public static void bfsIterativeLineByLine(TreeNode<Integer> root){
        if(root == null){
            System.out.println("tree is empty");
            return;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (true) {
            int nodeCount = queue.size();

            if(nodeCount == 0 )
                break;

            while (nodeCount > 0) {
                TreeNode<Integer> current = queue.poll();
                System.out.print(current.getData()+" ");
                nodeCount--;
                if (current.getLeft() != null) {
                    queue.add(current.getLeft());
                }
                if (current.getRight() != null) {
                    queue.add(current.getRight());
                }
            }
            System.out.println();
        }

    }

    public static void printCurrentLevel(TreeNode<Integer> root,int level){
        if(root == null)
            return;
        if(level == 1){
            System.out.print(root.getData()+" ");
        }else if(level > 1){
            printCurrentLevel(root.getLeft(),level-1);
            printCurrentLevel(root.getRight(),level-1);
        }

    }

    public static void printLevelOrder(TreeNode<Integer> root){
        int h = height1(root);
        for (int i = 1; i <=h ; i++) {
            printCurrentLevel(root,i);
            System.out.println();
        }
    }

    public static int height1(TreeNode<Integer> root){
        if(root == null)
            return 0;

        int leftHeight = height1(root.getLeft());
        int rightHeight = height1(root.getRight());
        return 1+ Math.max(leftHeight,rightHeight);
    }

   static int height(TreeNode<Integer> root)
    {
        if (root == null)
            return -1;
        else
        {
            /* compute  height of each subtree */
            int lheight = height(root.getLeft());
            int rheight = height(root.getRight());

            /* use the larger one */
            if (lheight > rheight)
                return(lheight+1);
            else return(rheight+1);
        }
    }

    //2. Depth First Traversal Recursive
      // a. PreOrder --> Node Left Right
      public static void preOrder(TreeNode<Integer> root){
        if(root != null){
            System.out.print(root.getData()+" ");
            preOrder(root.getLeft());
            preOrder(root.getRight());
        }
      }
    // b. InOrder --> Left Node  Right
    public static void inOrder(TreeNode<Integer> root){
        if(root != null){
            inOrder(root.getLeft());
            System.out.print(root.getData()+" ");
            inOrder(root.getRight());
        }
    }
    // c. PostOrder --> Left Node  Right
    public static void postOrder(TreeNode<Integer> root){
        if(root != null){
            postOrder(root.getLeft());
            postOrder(root.getRight());
            System.out.print(root.getData()+" ");
        }
    }

    //2. Depth First Traversal Iterative
      //a. PreOrder Traversal
      public static void preOrderIterative(TreeNode<Integer> root){
        if(root == null)
            return;

          Stack<TreeNode<Integer>> stack = new Stack<>();
          stack.push(root);
          while (!stack.isEmpty()){
              TreeNode<Integer> current = stack.pop();
              System.out.print(current.getData()+" ");
              if(current.getRight() != null){
                  stack.push(current.getRight());
              }
              if(current.getLeft() != null){
                  stack.push(current.getLeft());
              }
          }

      }
      //b. InOrder Traversal Iterative
      public static void inOrderIterative(TreeNode<Integer> current){
     //    TreeNode<Integer> current = root;
        Stack<TreeNode> stack = new Stack<>();
        while (!stack.isEmpty() || current != null){
            if(current != null){
                stack.push(current);
                current = current.getLeft();
            }else{
                current = stack.pop();
                System.out.print(current.getData()+" ");
                current = current.getRight();
            }
        }
      }
    //c. PostOrder Traversal Iterative using two stack
    public static void postOrderIterative(TreeNode<Integer> root){
        Stack<TreeNode> inputStack = new Stack<>();
        Stack<TreeNode> outputStack = new Stack<>();
        inputStack.push(root);
        while (!inputStack.isEmpty()){
            root = inputStack.pop();
            outputStack.push(root);

            if(root.getLeft() != null){
                inputStack.push(root.getLeft());
            }
            if(root.getRight() != null){
                inputStack.push(root.getRight());
            }
        }
        while (!outputStack.isEmpty()){
            root = outputStack.pop();
            System.out.print(root.getData()+" ");
        }

    }
    //c. PostOrder Traversal Iterative using One stack
    public static void postOrder1(TreeNode<Integer> root){
        TreeNode<Integer> current = root;
        Stack<TreeNode> stack = new Stack<>();
        while (!stack.isEmpty() || current != null){
            if(current != null) {
                stack.push(current);
                current = current.getLeft();
            }else{
                TreeNode<Integer> temp = stack.peek().getRight();
                if(temp == null){
                    //if right child doesn't exist then process stack top element
                    temp = stack.pop();
                    System.out.print(temp.getData()+" ");
                    // recursively check parent and right child if equal process it
                    while (!stack.isEmpty() && temp == stack.peek().right){
                        temp = stack.pop();
                        System.out.print(temp.getData()+" ");
                    }
                }else{
                    current = temp;
                }
            }
        }

    }



    public static int maxInBinaryHeap(TreeNode<Integer> root){
        if(root == null)
            return 0;
        int temp = root.getData();
        temp = Math.max(temp,maxInBinaryHeap(root.getLeft()));
        temp = Math.max(temp,maxInBinaryHeap(root.getRight()));
        return temp;
    }
    public static int maxInBinaryHeap1(TreeNode<Integer> root){
        if(root == null)
            return 0;
        int leftMax = maxInBinaryHeap1(root.getLeft());
        int rightMax = maxInBinaryHeap1(root.getRight());
        return Math.max(Math.max(leftMax,rightMax), root.getData());
    }


        public static void main(String[] args) {
//            TreeNode<Integer> node1 = new TreeNode<>(4);
//            TreeNode<Integer> node2 = new TreeNode<>(3);
//            TreeNode<Integer> node3 = new TreeNode<>(7);
//            TreeNode<Integer> node4 = new TreeNode<>(5);
//            TreeNode<Integer> node5 = new TreeNode<>(8);



//            node1.setLeft(node2);
//            node1.setRight(node3);
//            node2.setLeft(node4);
//            node2.setRight(node5);
            TreeNode<Integer> node1 = new TreeNode<>(10);
            TreeNode<Integer> node2 = new TreeNode<>(20);
            TreeNode<Integer> node3 = new TreeNode<>(30);
            TreeNode<Integer> node4 = new TreeNode<>(40);
            TreeNode<Integer> node5 = new TreeNode<>(50);
            TreeNode<Integer> node6 = new TreeNode<>(60);

            node1.setLeft(node2);
            node1.setRight(node3);
            node2.setLeft(node4);
            node3.setRight(node5);
            node5.setRight(node6);

            System.out.println(maxInBinaryHeap1(node1));
    }

    public static void test(){
        TreeNode<Integer> node1 = new TreeNode<>(10);
        TreeNode<Integer> node2 = new TreeNode<>(20);
        TreeNode<Integer> node3 = new TreeNode<>(30);
        TreeNode<Integer> node4 = new TreeNode<>(40);
        TreeNode<Integer> node5 = new TreeNode<>(50);
        TreeNode<Integer> node6 = new TreeNode<>(60);

        node1.setLeft(node2);
        node1.setRight(node3);
        node2.setLeft(node4);
        node3.setRight(node5);
        node5.setRight(node6);

        bfsIterativeLineByLine(node1);
        System.out.println("Height of Binary Tree :"+height1(node1));
        System.out.println("Print level by level recursive");
        printLevelOrder(node1);
        System.out.println();

        System.out.println("\nPre Order traversal of tree recursive\n");
        preOrder(node1);
        System.out.println("\nPre Order traversal of tree Iterative\n");
        preOrderIterative(node1);
        System.out.println("\n In Order traversal of tree recursive");
        inOrder(node1);
        System.out.println("\n In Order traversal of tree iterative");
        inOrderIterative(node1);
        System.out.println("\n Post Order traversal of tree");
        postOrder(node1);
        System.out.println("\n Post Order traversal of tree");
        postOrder1(node1);
    }
}
