package com.google.datastructure.tree.binarytree;

import com.gyan.datastructure.tree.TreeNode;
import com.gyan.datastructure.tree.v1.binarytree.Node;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.TreeMap;

public class PreorderTraversal {

    public static int maxLevel=0;
    public static int k=-1;

    //preorder node->left->right
    //1. recursive
    public static void solve1(Node root){
        if(root != null){
            System.out.print(root.data+"-->");
            solve1(root.left);
            solve1(root.right);
        }
    }

    //2. iterative
    public static void solve7(TreeNode<Integer> root) {
        if (root == null)
            return;

        Stack<TreeNode<Integer>> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode<Integer> current = stack.pop();
            System.out.print(current.getData() + " ");
            if (current.getRight() != null) {
                stack.push(current.getRight());
            }
            if (current.getLeft() != null) {
                stack.push(current.getLeft());
            }
        }
    }

    //print left view of binary tree recursive
    //time complexity O(n)
    public static void solve6(Node root,int level){
        if(root == null)
            return;

        if(maxLevel < level){
            System.out.println(root.data);
            maxLevel = level;
        }
        solve6(root.left,level+1);
        solve6(root.right,level+1);
    }

    //build tree when preorder is given
    public static Node  solve8(int[] arr,int n){
        k++;
        if(k >= n)
            return null;
        if(arr[k] == -1)
            return null;

        Node node = new Node(arr[k]);
        node.left = solve8(arr,n);
        node.right = solve8(arr,n);
        return node;
    }

    //create binary tree from preorder and inorder
    public static Node solve9(int[] inorder,int[] preorder,int start,int end){
        if(start> end)
            return null;
        Node root = new Node(preorder[++k]);
        int i=-1;
        for (int j = 0;  j<inorder.length ; j++) {
            if(inorder[j] == preorder[k]) {
                i = j;
                break;
            }
        }
        root.left=solve9(inorder,preorder,start,i-1);
        root.right=solve9(inorder,preorder,i+1,end);
        return root;
    }

    //find all ancestor of given node
    public static boolean solve10(Node root, int key, List<Node> current){
        if(root == null)
            return false;

        current.add(root);
        if(root.data == key)
            return true;
        if(solve10(root.left,key,current)||solve10(root.right,key,current))
            return true;
        current.remove(current.size()-1);
        return false;
    }

    public static List<Integer> solve10V1(Node root, int key, List<Integer> current){
        if(root == null)
            return null;

        current.add(root.data);
        if(root.data == key)
            return current;
        if((solve10V1(root.left,key,current) != null)||(solve10V1(root.right,key,current)!= null))
            return current;
        current.remove(current.size()-1);
        return null;
    }


    //find lowest common ancestor of given nodes
    public static Node solve11(Node root,int node1,int node2){
        List<Node> node1Ancestor = new ArrayList<>();
        List<Node> node2Ancestor = new ArrayList<>();
        if((!solve10(root,node1,node1Ancestor))||(!solve10(root,node2,node2Ancestor)))
            return null;
        int i=1;
        while (i<node1Ancestor.size()&&i<node2Ancestor.size()){
            if(node1Ancestor.get(i) != node2Ancestor.get(i)){
                return node1Ancestor.get(i-1);
            }
            i++;
        }
        return null;
    }
    //lowest common ancestor
    public static Node solve11V1(Node root,int n1,int n2){
        if(root == null)
            return null;
        if(root.data == n1 || root.data == n2)
            return root;

        Node temp1 = solve11V1(root.left,n1,n2);
        Node temp2 = solve11V1(root.right,n1,n2);

        if(temp1 != null && temp2 != null)
            return root;
        if(temp1 != null)
            return temp1;
        else
            return temp2;
    }
    //serialize given binary tree
    public static List<Integer> solve12(Node root,List<Integer> output){
        if(root == null){
            output.add(-1);
            return output;
        }
        output.add(root.data);
        solve12(root.left,output);
        solve12(root.right,output);
        return output;

    }

    //vertical sum of binary tree
    public static void solve13(Node root,TreeMap<Integer,Integer> output,int distance){
        if(root == null){
            return;
        }
        Integer temp = output.get(distance);
        if(temp == null){
            output.put(distance, root.data);
        }else{
            output.put(distance,temp+root.data);
        }
        solve13(root.left,output,distance-1);
        solve13(root.right,output,distance+1);
    }

    //vertical traversal of binary tree
    public static void solve14(Node root,int distance,TreeMap<Integer,List<Integer>> output){
        if (root == null)
            return;

        List<Integer> verticalList= output.get(distance);
        if(verticalList == null) {
           verticalList = new ArrayList<>();
           verticalList.add(root.data);
            output.put(distance, verticalList);
        }else {
           verticalList.add(root.data);
            output.put(distance, verticalList);
        }
        solve14(root.left,distance-1,output);
        solve14(root.right,distance+1,output);
    }

    //top view of binary tree
    public static void solve15(Node root,int distance,TreeMap<Integer,Integer> output){
        if(root == null)
            return;
        output.putIfAbsent(distance,root.data);
        solve15(root.left,distance-1,output);
        solve15(root.right,distance+1,output);
    }
    //bottom view of binary tree
    public static void solve16(Node root,int distance,TreeMap<Integer,Integer> output){
        if(root == null)
            return;
        output.put(distance,root.data);
        solve16(root.left,distance-1,output);
        solve16(root.right,distance+1,output);
    }

    //check given tree isomorphic or not
    public static boolean isIsomorphic(Node root1,Node root2){
        if(root1 == null && root2 == null)
            return true;
        if(root1 == null || root2 == null)
            return false;
        return (isIsomorphic(root1.left, root2.left) && isIsomorphic(root1.right,root2.right))
                ||
                (isIsomorphic(root1.left,root2.right)&&isIsomorphic(root1.right,root2.left));
    }


}
