package com.grokking.slowfastpointer;

public class Problem {

    public static boolean isHappyNumber(int n) {
         int fast=n;
         while (n>1){
             int slow=fast;
             n=digitSum(n);
             fast=n;
             if(slow == fast){
                 return false;
             }
         }
        // Replace this placeholder return statement with your code
        return true;
    }

    private static int digitSum(int n){
        int sum=0;
        while (n>0){
            int remainder = n%10;
            sum+=(remainder*remainder);
            n=n/10;
        }
        return sum;
    }




    public static int findDuplicate(int[] nums) {

        // Replace this placeholder return statement with your code
        for (int i=1;i< nums.length;i++){

        }

        return 0;
    }
}
