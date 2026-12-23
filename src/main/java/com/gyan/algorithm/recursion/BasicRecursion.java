package com.gyan.algorithm.recursion;

import com.gyan.algorithm.sorting.SortingUtil;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class BasicRecursion {

    //printing number from 1 to n
    // if we take least valid input
    // head recursion
    public static void solve1(int n){
        if(n==1){// since we have taken least valid input
            System.out.println(n); // so we are processing it.
            return;
        }
        solve1(n-1);
        System.out.println(n);
    }
    //if we take least invalid input
    public static void solve2(int n){
        if(n==0){// since we have taken least valid input
            return;        // so we are processing it.

        }
        solve1(n-1);
        System.out.println(n);
    }
    //printing number from 1 to n
    // if we take least valid input
    // tail recursion
    public static void solve3(int n,int base){
        if(base > n){// since we have taken least invalid input
            return;
        }
        System.out.println(base);
        solve3(n,base+1);

    }
    //if we take least valid input
    public static void solve4(int n,int base){
        if(n == base){// since we have taken least valid input
            System.out.println(base);     // so we are processing it.
            return;

        }
        solve4(n,base+1);
        System.out.println(base);
    }
    // printing number from n to 1
    // taking least invalid input
    public static void solve5(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        solve5(n-1);
    }

    // taking least valid input
    public static void solve6(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        solve6(n-1);
    }
    // height of a binary tree
    // height of binary tree is number of edges or number of nodes on the longest path from root to leaf node
    // we know that number of edges = number of node - 1
    // lets consider number of node as a height
    // the least invalid input is a null node so we are returning 0 in this case
    public static int solve7(Node root){
        if(root == null)
            return 0;

        int left = solve7(root.left);
        int right = solve7(root.right);
        return 1+Math.max(left,right);
    }
    // the least valid input a node having no left and right child. since we are considering least valid input
    // we will process this
    public static  int solve8(Node root){
        if(root == null){
            return 0;
        }
        if(root.left == null && root.right == null){
            return 1;
        }
        int left=0,right=0;
        if(root.left != null) {
             left = solve8(root.left);
        }
        if(root.right != null) {
             right = solve8(root.right);
        }
        return 1 + Math.max(left,right);
    }

    // lets consider number of edges as a height
    //for neighbour we know number of neighbour = node-1
    // lets take least invalid input which is null node
    // for a node having no right and left child we consider it has 0 neighbour so for null node we consider  -1 neighbour
    public static int solve9(Node root){
        if(root == null){
            return -1;
        }

        int left = solve9(root.left);
        int right = solve9(root.right);
        return 1+Math.max(left,right);
    }
    // lets take the case of least valid input which is a node having no left and right child
    // so this node will have 0 edges
    public static int solve10(Node root){
        if(root == null){
            return -1;
        }
        if(root.left == null && root.right == null){
            return 0;
        }
        int left=0,right=0;
        if(root.left != null) {
            left = solve10(root.left);
        }
        if(root.right != null) {
            right = solve10(root.right);
        }
        return 1 + Math.max(left,right);

    }
    //another way of finding height of binary tree
    public static int solve11(Node root){
        if(root == null)
            return 0;

        return Math.max(1+solve11(root.left),1+solve11(root.right));

    }

    // sort an array using recursion
    public static void sort(int[] elements,int pos){
        if(pos == 0){
            return;
        }

        int key = elements[pos];
        sort(elements,pos-1);
        insert(elements,pos,key);
    }

    private static void insert(int[] elements, int pos, int key) {

        if(pos == 0 || elements[pos-1] < key){
            elements[pos] = key;
            return;
        }


            int temp = elements[pos-1];
            insert(elements,pos-1,key);
            elements[pos] = temp;
    }

    public static void sort(int[] arr,int start,int end){
        if(start == end)
            return;

        int key = arr[end];
        sort(arr,start,end-1);
        insert(arr,start,end-1,key);
    }

    private static void insert(int[] arr, int start, int end, int key) {
        if(start>end){
            arr[start] = key;
            return;
        }
        if(arr[end]<key){
            arr[end+1] = key;
            return;
        }

        int temp = arr[end];
        insert(arr,start,end-1,key);
        arr[end+1]=temp;

    }

    // sort a stack using recursion
    public static void sortStack(Stack<Integer> stack ){
        if(stack.size() == 1){
            return;
        }

        int key = stack.pop();
        sortStack(stack);
        insertStack(stack,key);
    }

    private static void insertStack(Stack<Integer> stack, int key) {
        if(stack.isEmpty() || stack.peek()<key){
            stack.push(key);
            return;
        }

        int temp = stack.pop();
        insertStack(stack,key);
        stack.push(temp);
        Queue<Integer> queue = new ArrayDeque<>();

    }

    public static int stackMiddleDelete(Stack<Integer> stack,int mid){
        if(mid == 1){
          return   stack.pop();
        }

        int key = stack.pop();
       int result= stackMiddleDelete(stack,mid-1);
        stack.push(key);
        return result;
    }

    // reverse stack using recursion
    public static void reverseStack(Stack<Integer> stack){
        if(stack.size() == 1){
            return;
        }

        int key = stack.pop();
        reverseStack(stack);
        insertIntoStack(stack,key);
    }

    private static void insertIntoStack(Stack<Integer> stack, int key) {
        if(stack.isEmpty()){
            stack.push(key);
            return;
        }

        int temp = stack.pop();
        insertIntoStack(stack,key);
        stack.push(temp);
    }
    public static int generateKthSymbolGrammar(int n,int k){
        if(n==1 && k==1){
            return 0;
        }

        int mid = (int) Math.pow(2,n-1)/2;
        if(k <= mid)
            return generateKthSymbolGrammar(n-1,k);
        else {
            int result = generateKthSymbolGrammar(n - 1, k - mid);
            return result == 0?1:0;
        }
    }
    public static void generateKthSymbolGrammar(int n){
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <= Math.pow(2,i-1) ; j++) {
                System.out.print(generateKthSymbolGrammar(i,j)+"\t");
            }
            System.out.println();
        }
    }

    //sum of digit using recursion
    public static int solve11(int n){
        if(n==0)
            return 0;
        return n%10+solve11(n/10);
    }

    //cut rod
    public static int solve12(int n,int a,int b,int c) {
        if (n < 0)
            return -1;
        if (n == 0)
            return 0;
        int result = Math.max(solve12(n - a, a, b, c), Math.max(solve12(n - b, a, b, c), solve12(n - c, a, b, c)));
        return result == -1 ? -1 : 1 + result;

    }

    public static void solve13(String s, int n, String temp, List<String> result){
        if(n==0){
            result.add(temp);
            return ;
        }
        solve13(s,n-1,temp,result);
        solve13(s,n-1,temp+s.charAt(n-1),result);
    }

    //this function move n plates from source to destination using helper
    public static void towerOfHanoi(char source,char helper,char destination,int n){
        if(n==0){
            return;
        }

        towerOfHanoi(source,destination,helper,n-1);
        System.out.println("Moving plate-"+n+" from "+source+" to "+destination);
        towerOfHanoi(helper,source,destination,n-1);
    }
    public static void main(String[] args) {
       towerOfHanoi('A','B','C',4);

    }





    static Node createBinaryTree(){
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);

        Node root1 = null;
        node1.left  = node2;
        node1.right = node3;
        node2.left  = node4;
        node2.right = node5;
        node3.right = node6;
        node5.left  = node7;
        node7.right = node8;
        node8.right = node9;
        return node1;
    }

    static class Node{
        int data;
        Node left,right;

        public Node(int data) {
            this.data = data;
        }
    }


}
