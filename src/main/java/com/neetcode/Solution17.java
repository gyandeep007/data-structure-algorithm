package com.neetcode;

public class Solution17 {
    public static int[] solve1(int[] arr){
        int[] threeLargestNumber = {Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE};
        for(int num:arr){
            update(threeLargestNumber,num);
        }
        return  threeLargestNumber;
    }

    private static void update(int[] threeLargestNumber, int num) {
        for(int i=2;i>=0;i--){
            if(threeLargestNumber[i] == Integer.MIN_VALUE){
                threeLargestNumber[i] = num;
                return;
            }else if(threeLargestNumber[i]<num){
                int temp = threeLargestNumber[i];
                threeLargestNumber[i] = num;
                num = temp;
            }
        }
    }
}
