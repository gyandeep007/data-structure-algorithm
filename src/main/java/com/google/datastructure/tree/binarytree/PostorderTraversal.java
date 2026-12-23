package com.google.datastructure.tree.binarytree;


import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

public class PostorderTraversal {
    private static int HEIGHT=0;
    //2. using 2 stack
    public static void solve10 (Node root){
        if(root == null)
            return;
        ArrayDeque<Node> stack1 = new ArrayDeque<>();
        ArrayDeque<Node> stack2 = new ArrayDeque<>();
        Node current = root;
        stack1.push(current);
        while (!stack1.isEmpty()){
            current = stack1.pop();
            stack2.push(current);
            if(current.left != null)
                stack1.push(current.left);
            if(current.right != null)
                stack1.push(current.right);
        }
        while (!stack2.isEmpty()){
            System.out.print(stack2.pop().data+"-->");
        }
    }

    //postorder left->right->node
    //1. recursive
    public static void solve8(Node root){
        if(root != null){
            solve8(root.left);
            solve8(root.right);
            System.out.print(root.data+"-->");

        }
    }

    //2. iterative using 1 stack
    public static void solve9(Node root){
        ArrayDeque<Node> stack = new ArrayDeque<>();
        Node current = root;
        while (!stack.isEmpty() || current != null){
            if(current != null){
                if(current.right != null){
                    stack.push(current.right);
                }
                stack.push(current);
                current = current.left;
            }else{
                current = stack.pop();
                if(current != null && (!stack.isEmpty() && current.right == stack.peek())){
                    Node temp = stack.pop();
                    stack.push(current);
                    current = temp;
                }else{
                    System.out.print(current.data+"-->");
                    current=null;
                }
            }
        }
    }

    //height of a binary tree
    //time complexity O(n)
    // space complexity O(h) where h is height of binary tree
    public static int solve1(Node root){
        if(root == null)
            return 0;

        int leftHeight = solve1(root.left);
        int rightHeight = solve1(root.right);
        return 1+Math.max(leftHeight,rightHeight);
    }

    //print nodes at distance k
    //time complexity O(n)
    // space complexity O(h) where h is height of binary tree
    public static void solve2(Node root,int k){
        if(root == null)
            return;
        if(k==0) {
            System.out.print(root.data+"\t");
            return;
        }
        solve2(root.left,k-1);
        solve2(root.right,k-1);
    }

    //calculate size of a binary tree number of nodes
    // time complexity O(n)
    // space complexity o(h)
    public static int solve3(Node root){
        if(root == null)
            return 0;

        int leftCount = solve3(root.left);
        int rightCount = solve3(root.right);
        return 1+(leftCount+rightCount);
    }

    //maximum in binary tree
    // time complexity O(n)
    // space complexity o(h)
    public static int solve4(Node root){
        if(root == null)
            return Integer.MIN_VALUE;

        int leftChildValue=solve4(root.left);
        int rightChildValue=solve4(root.right);
        return Math.max(root.data,Math.max(leftChildValue,rightChildValue));

    }

    //children sum property
    public static boolean solve7(Node root){
        if(root == null)
            return  true;
        if(root.left == null && root.right == null){
            return true;
        }
        int sum = 0;
        if(root.left != null)
            sum += root.left.data;
        if(root.right != null)
            sum += root.right.data;
        return (root.data ==sum)
           && solve7(root.left) && solve7(root.right);
    }

    public static int solve14(Node root){
        if(root == null)
            return 0;
        int leftSum = solve14(root.left);
        int rightSum = solve14(root.right);
        return root.data+leftSum+rightSum;
    }

    //calculate diameter of binary tree
    // there will be two cases
    //1. diameter will pass through root then diameter will be 1 + leftHeight + rightHeight
    //2. if diameter passes through subtree of a root then diameter will be maximum of diameter passes
    // through left subtree and right subtree
    //time complexity of below approach is O(n2) because we are calculating height of each node every time
    public static int solve13(Node root){
        if(root == null)
            return 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        //diameter passes through subtree
        int ld = solve13(root.left);
        int rd = solve13(root.right);
        // diameter when passes through root
        int d =1+leftHeight+rightHeight;

        return Math.max(d,Math.max(ld,rd));

    }

    //efficient solution for finding diameter
    public static NodeInfo diameter(Node root){
        if(root == null)
            return new NodeInfo(0,0);
        NodeInfo leftNode = diameter(root.left);
        NodeInfo rightNode = diameter(root.right);
        int diameter = 1+leftNode.height+rightNode.height;
        int finalDiameter = Math.max(diameter,Math.max(leftNode.diameter,rightNode.diameter));
        int height = 1+Math.max(leftNode.height,rightNode.height);
         return new NodeInfo(finalDiameter,height);
    }

    // check given tree is height balanced tree
    public static boolean checkBalance(Node root){
        if(root == null)
            return false;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return Math.abs(leftHeight-rightHeight)<=1 && checkBalance(root.left)&&checkBalance(root.right);

    }

    public static NodeBalance checkBalanceV1(Node root){
        if(root == null)
            return new NodeBalance(true,0);

        NodeBalance leftNode = checkBalanceV1(root.left);
        NodeBalance rightNode = checkBalanceV1(root.right);

        boolean rootBalance = Math.abs(leftNode.height-rightNode.height)<=1&& leftNode.balanced&& rightNode.balanced;
        int rootHeight = 1 + Math.max(leftNode.height, rightNode.height);
        return new NodeBalance(rootBalance,rootHeight);

    }

    //count nodes in complete binary tree
    public static int solve15(Node root){
        if(root == null)
            return 0;
        int lh = 0;
        int rh = 0;
        Node current = root;
        while (current != null){
            lh++;
            current=current.left;
        }
        current = root;
        while (current != null){
            rh++;
            current=current.right;
        }
        if(lh == rh)
            return (int)Math.pow(2,lh)-1;
        return 1+solve15(root.left)+solve15(root.right);
    }


    public static int height(Node root){
        if (root == null)
            return 0;

        int left =height(root.left);
        int right = height(root.right);
        return 1+Math.max(left,right);
    }

    //counting subtrees where nodes some to a specific value
    public static int countSum(Node root,int sum){
        if(root == null)
            return 0;
        int leftSum = getSum(root.left);
        int rightSum = getSum(root.right);

        int rootSum = root.data+leftSum+rightSum;
        if(rootSum == sum)
            return 1+countSum(root.left,sum)+countSum(root.right,sum);
        else
            return countSum(root.left,sum)+countSum(root.right,sum);

    }
    public static Pair<Integer,Integer> countSum1(Node root, int sum){
        if(root == null)
            return Pair.of(0,0);
        Pair leftSum = countSum1(root.left,sum);
        Pair rightSum = countSum1(root.right,sum);

        int rootSum = root.data+(int)leftSum.getRight()+(int)rightSum.getRight();
        if(rootSum == sum)
            return Pair.of(1+(int)leftSum.getKey()+(int)rightSum.getKey(),
                   root.data+ (int)leftSum.getValue()+(int)rightSum.getValue());
        else
            return Pair.of((int)leftSum.getKey()+(int)rightSum.getKey(),
                    root.data+(int)leftSum.getValue()+(int)rightSum.getValue());

    }

    private static int getSum(Node root) {
        if(root == null)
            return 0;
        return root.data+getSum(root.left)+getSum(root.right);
    }

    //find if a given binary tree is a subtree of another binary tree
    //time complexity O(N*M)
    public static boolean isSubtree(Node target,Node source){
        if(source == null)
            return true;
        if(target == null)
            return false;

        if(isIdentical(target,source))
            return true;
        return isSubtree(target.left,source)||isSubtree(target.right,source);
    }

    private static boolean isIdentical(Node target, Node source) {
        if(target == null && source == null)
            return true;
        if(target != null && source != null)
            return target.data == source.data &&
                    isIdentical(target.left,source.left)&&
                    isIdentical(target.right,source.right);
        //if one of them is null return false
        return false;
    }
     //largest independent subset size
    public static int solve16(Node root){
        if(root == null)
            return 0;

        int size_ex = solve16(root.left)+solve16(root.right);

        int size_in = 1;
        if(root.left != null){
            size_in = size_in+solve16(root.left.left)+solve16(root.left.right);
        }
        if(root.right != null){
            size_in = size_in+solve16(root.right.left)+solve16(root.right.right);
        }
        return Math.max(size_in,size_ex);
    }
    public static int solve16V1(LisNode root){
        if(root == null)
            return 0;

        if(root.liss != -1)
            return root.liss;

        int size_ex = solve16V1(root.left)+solve16V1(root.right);

        int size_in = 1;
        if(root.left != null){
            size_in = size_in+solve16V1(root.left.left)+solve16V1(root.left.right);
        }
        if(root.right != null){
            size_in = size_in+solve16V1(root.right.left)+solve16V1(root.right.right);
        }
        return root.liss = Math.max(size_in,size_ex);
    }

    public static class LisNode{
        int data;
        int liss;
        LisNode left;
        LisNode right;
        public LisNode(int data){
            this.data=data;
            this.liss = -1;
        }
    }

    //Clone a binary tree with random pointers

    public static Node copySpecialBinaryTree(Node root){
        if(root == null)
            return null;
        Map<Node,Node> map = new HashMap<>();
        copyLeftRightNode(root,map);
        updateRandomPointer(root,map);
        return map.get(root);
    }

    private static void updateRandomPointer(Node root, Map<Node, Node> map) {
        if(map.get(root) == null)
            return;
        map.get(root).random = map.get(root.random);
        updateRandomPointer(root.left,map);
        updateRandomPointer(root.right,map);
    }

    private static Node copyLeftRightNode(Node root, Map<Node, Node> map) {
        if(root == null)
            return null;
        map.put(root,new Node(root.data));
        map.get(root).left = copyLeftRightNode(root.left,map);
        map.get(root).right = copyLeftRightNode(root.right,map);
        return map.get(root);
    }
    public static void preorder(Node root)
    {
        if (root == null) {
            return;
        }

        // print the current node's data
        System.out.print(root.data + " —> (");

        // print left child's data
        System.out.print((root.left != null ? root.left.data : "X") + ", ");

        // print the right child's data
        System.out.print((root.right != null ? root.right.data : "X") + ", ");

        // print the random child's data
        System.out.println((root.random != null ? root.random.data : "X") + ")");

        // recur for the left and right subtree
        preorder(root.left);
        preorder(root.right);
    }

    static class NodeInfo{
        int diameter;
        int height;

        public NodeInfo(int diameter, int height) {
            this.diameter = diameter;
            this.height = height;
        }
    }
    static class NodeBalance{
        boolean balanced;
        int height;

        public NodeBalance(boolean balanced, int height) {
            this.balanced = balanced;
            this.height = height;
        }
    }

//    public static String solve17(Node root,int val,String path){
//        if(root==null)
//            return null;
//        if(root.data==val)
//            return path;
//        path=path+root.data;
//    String ans=    solve17(root.left,val,path);
//    if(ans)
//        solve17(root.right,val,path);
//    }
}
