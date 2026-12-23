package com.neetcode;

import java.util.*;

public class FindNodeDistanceK {

    public static List<Integer> findNodes(Node root,int k,int t){
        List<Integer> output = new ArrayList<>();
        Map<Integer,Node> map = new HashMap<>();
        populateNodesToParent(map,root);
        Node target = findTarget(root,t);
        findNodesUtil(target,output,k,map,t);
        return output;
    }

    private static void findNodesUtil(Node root, List<Integer> output, int k,Map<Integer,Node> map,int target) {
        if(root == null)
            return;

        if(k==0 && root.data!=target){
            output.add(root.data);
            return;
        }

        if(root.left != null && root.left.data != target){
            findNodesUtil(root.left,output,k-1,map,target);
        }
        if(root.right!=null && root.right.data != target){
            findNodesUtil(root.right,output,k-1,map,target);
        }
        if(map.get(root.data) != null &&  map.get(root.data).data!=target){
            findNodesUtil(map.get(root.data),output,k-1,map,target);
        }

    }

    public static void populateNodesToParent(Map<Integer,Node> map,Node root){
        Stack<Node> stack = new Stack<>();
        map.put(root.data,null);
        stack.add(root);
        while (!stack.isEmpty()){
            Node current = stack.pop();
            if(current.left!=null){
                map.put(current.left.data,current);
                stack.push(current.left);
            }
            if(current.right!=null){
                map.put(current.right.data,current);
                stack.push(current.right);
            }
        }

    }

    public static Node findTarget(Node root,int target){
        if(root == null)
            return null;
        if(root.data== target){
            return root;
        }

        Node left = findTarget(root.left,target);
        if(left!=null){
            return left;
        }
        Node right = findTarget(root.right,target);
        if(right!=null){
            return right;
        }
        return null;
    }

    public static class Node {
        int data;
        Node left,right;

        public Node(int data) {
            this.data = data;
        }
    }
}
