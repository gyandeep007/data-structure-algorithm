package com.google.datastructure.tree.binarytree;





import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

import java.util.*;



public class Problem {

    public static Node prev=null;
    public static int preIndex=0;

    static int[] dp= new int[6];



    //maximum width of binary tree
    public static int solve10(Node root){
        if( root == null)
            return 0;
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        int maxWidth = -1;
        while (true){
            int count = queue.size();
            if(count == 0)
                break;
            maxWidth = Math.max(maxWidth,count);
            while (count>0){
                Node cur = queue.poll();
                count--;
                if(cur.left != null)
                    queue.add(cur.left);
                if(cur.right != null)
                    queue.add(cur.right);

            }
        }
       return maxWidth;
    }





    //lowest common ancestor
    public static Node solve14(Node root,int n1,int n2){
        if(root == null)
            return null;
        if(root.data == n1 || root.data == n2)
            return root;

        Node temp1 = solve14(root.left,n1,n2);
        Node temp2 = solve14(root.right,n1,n2);

        if(temp1 != null && temp2 != null)
            return root;
        if(temp1 != null)
            return temp1;
        else
            return temp2;
    }

    // use the concept of horizontal distance
    //vertical sum in binary tree
    public static void solve15(Node root, int hd, TreeMap<Integer, Integer> map){
        if(root == null)
            return;
        solve15(root.left,hd-1,map);
        int vsum = map.get(hd)==null?0:map.get(hd);
        vsum +=root.data;
        map.put(hd,vsum);
        solve15(root.right,hd+1,map);
    }
    //vertical traversal in binary tree
    public static void solve16(Node root, int hd, TreeMap<Integer, List<Integer>> map){
        if(root == null)
            return;
        solve16(root.left,hd-1,map);
        List<Integer> list = map.get(hd)==null?new ArrayList<>() :map.get(hd);
        list.add(root.data);
        map.put(hd,list);
        solve16(root.right,hd+1,map);
    }

    //top view of binary tree
    public static void solve17(Node root, int hd, TreeMap<Integer, Integer> map){
        if(root == null)
            return;
        map.putIfAbsent(hd,root.data);
        solve17(root.left,hd-1,map);

        solve17(root.right,hd+1,map);
    }

    //bottom view of binary tree
    public static void solve18(Node root, int hd, TreeMap<Integer, Integer> map){
        if(root == null)
            return;
        map.put(hd,root.data);
        solve18(root.left,hd-1,map);

        solve18(root.right,hd+1,map);

    }
    //count number of binary tree
    public static int solve19(int n){
        if(n==0||n==1)
            return 1;
        if(dp[n] !=0){
            return dp[n];
        }

        int count=0;
        for (int i = 0; i <n ; i++) {
            int leftCount = solve19(i);
            int rightCount = solve19(n-1-i);
            count+=(leftCount*rightCount);
        }
        return dp[n]=count;
    }
    //using dp
    public static int countBinaryTree(int n){
        int[] dp = new int[n+1];
        dp[0] = 1;
        for (int i = 1; i <=n ; i++) {
            int count = 0;
            for (int j = 0; j <i   ; j++) {
                int leftCount = dp[j];
                int rightCount=dp[i-1-j];
                count += (leftCount*rightCount);
            }
            dp[i] = count;
        }
        return dp[n];
    }

    //branch sum
    public static void solve20(Node root,int sum,List<Integer> output){
        if(root == null)
            return;
        sum = sum+root.data;
        if(root.left == null && root.right == null){
            output.add(sum);
            return;
        }
        solve20(root.left,sum,output);
        solve20(root.right,sum,output);

    }
    //invert binary tree
    public static void invertBinaryTree(Node root){
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()){
            Node current = queue.poll();
            swapNode(current);
            if(current.left != null)
                queue.add(current.left);
            if(current.right != null)
                queue.add(current.right);
        }

    }

    public static void swapNode(Node root){
        Node rightChild = root.right;
        root.right = root.left;
        root.left = rightChild;
    }

    //find successor
    public static int solve21(Node root,int key,int[] prevNode){
        if(root == null)
            return -1;
        int result = solve21(root.left,key,prevNode);
        if(result != -1)
            return result;
        if(prevNode[0] == key)
            return root.data;
        prevNode[0] = root.data;
        return solve21(root.right,key,prevNode);

    }

    //max path sum in binary tree
    public static int maxPathSum(Node root) {

        NodeInfo info = maxPathSumUtil(root);
        return info.pathSum>info.branchSum?info.pathSum:info.branchSum;

    }

    public static NodeInfo maxPathSumUtil(Node root){
        if(root == null){
            return NodeInfo.of(-10000,-10000);
        }

        NodeInfo left = maxPathSumUtil(root.left);
        NodeInfo right = maxPathSumUtil(root.right);

        int maxChildBranchSum = Math.max(left.branchSum,right.branchSum);
        int rootBranchSum = Math.max(maxChildBranchSum+root.data,root.data);
        int rootPathSum = Math.max(rootBranchSum,left.branchSum+root.data+right.branchSum);
        int maxPathSum = Math.max(rootPathSum,Math.max(left.pathSum,right.pathSum));
        return NodeInfo.of(rootBranchSum,maxPathSum);
    }
    public static class NodeInfo{
        int pathSum;
        int branchSum;

        public NodeInfo(int branchSum,int pathSum){
            this.branchSum = branchSum;
            this.pathSum = pathSum;
        }
        public static NodeInfo of(int branchSum,int pathSum){
            return new NodeInfo(branchSum,pathSum);
        }
    }

    //create binary tree using inorder+preorder
    public static int findIndex(int[] arr,int start,int end,int value){
        int i;
        for (i=start;i<=end;i++){
            if(arr[i] == value)
                return i;
        }
        return i;
    }

    public static Node makeTree(int[] inorder,int[] preorder,int start,int end){

        if(start>end)
            return null;

        int rootIndex =  findIndex(inorder,start,end,preorder[preIndex]);
        Node root = new Node(preorder[preIndex++]);
        if(start==end)
            return root;
        root.left = makeTree(inorder,preorder,start,rootIndex-1);
        root.right = makeTree(inorder,preorder,rootIndex+1,end);
        return root;
    }

    //print nodes at distance k from given node
    public static List<Integer> solve22(Node root,int target,int k){
       Map<Integer,Node> parentMap = new HashMap<>();
       Node current = findTarget(root,target,parentMap);
       if(current == null)
           return Collections.EMPTY_LIST;

       Queue<Pair<Node,Integer>> queue = new ArrayDeque<>();
       queue.add(new ImmutablePair<>(current,0));
       List<Integer> nodes = new LinkedList<>();
       Set<Integer> visited = new HashSet<>();
       visited.add(current.data);
       int level=1;
       while (true){
           int count = queue.size();
           if(count==0)
               break;

       while (count>0) {
           Pair<Node, Integer> temp = queue.poll();
           count--;
           if (temp.getValue() == k)
               nodes.add(temp.getKey().data);
           if (temp.getKey().left != null && !visited.contains(temp.getKey().left.data)) {
               queue.add(new ImmutablePair<>(temp.getKey().left, level));
               visited.add(temp.getKey().left.data);
           }
           if (temp.getKey().right != null && !visited.contains(temp.getKey().right.data)) {
               queue.add(new ImmutablePair<>(temp.getKey().right, level));
               visited.add(temp.getKey().right.data);
           }
           if (parentMap.get(temp.getKey().data) != null && !visited.contains(parentMap.get(temp.getKey().data).data)) {
               queue.add(new ImmutablePair<>(parentMap.get(temp.getKey().data), level));
               visited.add(parentMap.get(temp.getKey().data).data);
           }
       }
           level++;
       }
       return nodes;
    }

    public static Node findTarget(Node root,int target,Map<Integer,Node> parentMap){
       if(root == null)
           return null;
       if(root.data == target)
           return root;
       Node temp;
       if(root.left != null){
           parentMap.put(root.left.data,root);
       }
        temp = findTarget(root.left,target,parentMap);
       if(temp != null)
           return temp;
        if(root.right != null){
            parentMap.put(root.right.data,root);
        }
         temp = findTarget(root.right,target,parentMap);
        if(temp != null)
            return temp;
        return null;
    }

    //find ancestors of a given node in binary tree
    public static boolean findAncestors(Node root,int target,List<Integer> ancestors){
        if(root==null)
            return false;
        if(root.data == target)
            return true;
        ancestors.add(root.data);
        if(findAncestors(root.left,target,ancestors)||findAncestors(root.right,target,ancestors))
            return true;
        ancestors.remove(ancestors.size()-1);
        return false;
    }

    //0-1 encoding of binary tree
    public static void solve23(Node root,StringBuilder sb){
        if(root==null) {
            sb.append(0);
            return;
        }
        sb.append(1);
        solve23(root.left,sb);
        solve23(root.right,sb);
    }



}
