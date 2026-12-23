package com.gyan.problemsolving.dp;

public class MatrixChainMultiplication {
    static int[][] t = new int[1000][1000];
    public static int solve1(int[] arr,int i,int j){
        if(i>=j)
            return 0;

        int ans=Integer.MAX_VALUE;
        for (int k = i; k <j ; k++) {
            int temp = solve1(arr,i,k)+solve1(arr,k+1,j)+arr[i-1]*arr[k]*arr[j];
            ans = Math.min(ans,temp);
        }
        return ans;
    }

    public static int solve11(int[] arr,int start,int end){
        if(start+1>=end){
            return 0;
        }

        int ans = Integer.MAX_VALUE;
        for(int k=start+1;k<end;k++){
            int temp = solve11(arr,start,k)+solve11(arr,k,end)+arr[start]*arr[k]*arr[end];
            ans=Math.min(ans,temp);
        }
        return ans;
    }

    public static int solve2(int[] arr,int i,int j){
        if(i>=j)
            return 0;

        if(t[i][j] != -1){
            System.out.println("getting value from cache "+i+":"+j);
            return t[i][j];
        }
        int ans=Integer.MAX_VALUE;
        for (int k = i; k <j ; k++) {
            int temp = solve1(arr,i,k)+solve1(arr,k+1,j)+arr[i-1]*arr[k]*arr[j];
            ans = Math.min(ans,temp);
        }
        return t[i][j]=ans;
    }

    //palindrome partitioning
    public static int solve3(String s,int i,int j){
        if(i>j)
            return 0;
        if(i==j || isPalindrome(s,i,j))
            return 0;
        int ans = Integer.MAX_VALUE;
        for (int k = i; k <j ; k++) {
            int temp = 1+solve3(s,i,k)+solve3(s,k+1,j);
            ans = Math.min(ans,temp);
        }
        return ans;
    }

    private static boolean isPalindrome(String s,int start,int end){
        while (start<end){
            if(s.charAt(start) != s.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }

    //Check if a string is a scrambled form of another string
    public static boolean solve4(String s1,String s2){

        System.out.println("s1:"+s1+" s2:"+s2);
        if(s1.length() != s2.length())
            return false;
        if(s1.equals(s2))
            return true;

        for (int k = 1; k <s1.length() ; k++) {
          if(solve4(s1.substring(0,k),s2.substring(0,k)) &&
                  solve4(s1.substring(k),s2.substring(k))){
              return true;
            }
          if(solve4(s1.substring(0,k),s2.substring(s2.length()-k))&&solve4(s1.substring(k),s2.substring(0,k))){
              return true;
          }
        }
        return false;
    }

    //egg dropping - find minimum number of trials to find the critical floor
    public static int solve5(int n,int k){
        if(k==0 || k==1)
            return k;

        if(n==1)
            return k;
        int ans = Integer.MAX_VALUE;
        for (int i = 1; i <=k ; i++) {
               int temp = Math.max(solve5(n-1,i-1),solve5(n,k-i));
             ans = Math.min(ans,temp);
        }
        return ans+1;
    }
}
