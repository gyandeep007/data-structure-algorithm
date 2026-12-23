package com.google.competitive.array;

public class MajorityElementProblem {

    public static int solve(int[] arr){
        int majorityElement = findMajorityElement(arr);
        return verify(arr,majorityElement)?majorityElement:-1;
    }

    private static int findMajorityElement(int[] arr){
        int m=0;
        int count=0;

        for (int i = 0; i <arr.length ; i++) {
            if(count==0){
                m=arr[i];
                count=1;
            }else if(arr[i] == m)
                count++;
            else
                count--;
        }
        return m;
    }
    private static boolean verify(int[] arr,int m){
        int count=0;
        for (int i:arr){
            if(i==m)
                count++;
        }
        return count>=arr.length/2?true:false;
    }
}
