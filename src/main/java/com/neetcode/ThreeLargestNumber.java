package com.neetcode;

public class ThreeLargestNumber {


    public static int[] solve(int[] arr){
        int[] result = {Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE};
        for(int num:arr){
            update(result,num);
        }
        return result;
    }

    private static void update(int[] arr,int key){
        int i = arr.length-1;
        while (i>=0 ){
            if(key<arr[i]){
                i--;
             continue;
            }else{
                int temp = arr[i];
                arr[i] = key;
                key = temp;
            }
            i--;
        }
    }
}
