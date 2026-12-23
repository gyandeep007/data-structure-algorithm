package com.google.datastructure.tree.binarysearchtree;


public class Problem {
    private static Node floor=null;
    private static Node ceil=null;
    static int[] t = new int[1000];
    //floor in BST (largest value smaller than or equal to key
    // recursive way
    public static Node solve1(Node root, int key){
        if(root == null || root.data == key)
            return root;
        if(root.data < key){
            floor = root;
            solve1(root.right,key);
        }
        if(root.data > key)
            solve1(root.left,key);

        return floor;
    }
   // iterative way
    public static Node solve2(Node root, int key){
        Node floor = null;
        Node current = root;
        while (current!= null){
            if(current.data == key)
                return current;
            else if(current.data > key)
                current = current.left;
            else{
                floor = current;
                current=current.right;
            }

        }
        return floor;
    }

    // ceil in BST smallest value greater than or equal to key
    // recursive way
    public static Node solve3(Node root, int key){
        if(root == null || root.data == key)
            return root;
        if(root.data < key)
            solve3(root.right,key);
        if(root.data > key){
            ceil = root;
            solve3(root.left,key);
        }

       return ceil;
    }
    //iterative
    public static Node solve4(Node root, int key){
        Node ceil = null;
        Node current = root;
        while (current!=null){
            if(current.data == key)
                return current;
            else if(current.data> key){
                ceil = current;
                current=current.left;
            }else{
                current=current.right;
            }
        }
        return ceil;
    }



    //check for bst
    public static boolean solve5(Node root, int low, int high){
        if(root == null)
            return true;
        if(root.data > low && root.data < high
          && solve5(root.left,low,root.data) && solve5(root.right,root.data,high))
            return true;

        return false;
    }

    //count BST
    public static int solve6(int n){
        if(n==0 || n==1)
            return 1;

        int ans = 0;
        for (int i = 1; i <=n ; i++) {
            int leftSubtree = solve6(i-1);
            int rightSubtree = solve6(n-i);
            ans+=(rightSubtree*leftSubtree);
        }
        return ans;

    }

    //adding dp memoization
    public static int solve7(int n){
        if(n==0 || n==1)
            return 1;
        if(t[n] != -1) {
            System.out.println("getting value from cache n: "+n);
            return t[n];
        }

        int ans = 0;
        for (int i = 1; i <= n ; i++) {
            int leftCount = solve7(i-1);
            int rightCount = solve7(n-i);
            ans+=leftCount*rightCount;
        }
        return t[n] = ans;
    }

    //adding dp bottom up
    public static int solve8(int n){
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <=n ; i++) {
            for (int j = 1; j <=i ; j++) {
                dp[i] += dp[j-1]*dp[i-j];
            }


        }
      return dp[n];
    }


    //ceiling from left side
    public static void solve9(int[] arr,int n){
        System.out.println(-1);
        for (int i = 1; i <n ; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 0; j <i ; j++) {
                if(arr[j] > arr[i])
                    min = Math.min(min,arr[j]-arr[i]);

            }
            if(min == Integer.MAX_VALUE)
                System.out.println(-1);
            else
                System.out.println(min+arr[i]);
        }
    }
}
