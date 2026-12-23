package com.gyan.algorithm.stack;

import com.gyan.algorithm.AlgorithmUtil;

import java.util.Stack;

public class MaximumAreaHistogram {

    public static int[] NSL(int[] arr,int n){
        int[] nsl = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i=0;i<n;i++){
            while (!stack.isEmpty() && arr[stack.peek()]>= arr[i]){
                stack.pop();
            }
            nsl[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(i);
        }
        return nsl;
    }
    public static int[] NSR(int[] arr,int n){
        int[] nsr = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = n-1; i >=0 ; i--) {
            while (!stack.isEmpty() && arr[stack.peek()]>= arr[i])
                stack.pop();
            nsr[i] = stack.isEmpty()?n:stack.peek();
            stack.push(i);
        }
        return nsr;
    }

    public static int[] getWidth(int[] arr,int n){
        int[] nsl= NSL(arr,n);
        int[] nsr = NSR(arr,n);
        int[] width = new int[n];
        for (int i = 0; i <n ; i++) {
            width[i] = nsr[i]-nsl[i]-1;
        }
        return width;
    }

    public static int maxAreaHistogram(int[]  arr,int n){

        int[] width = getWidth(arr,n);
        int maxArea = Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
            int area = arr[i]*width[i];
            maxArea = Math.max(maxArea,area);
        }
        return maxArea;
    }

    public static int[] NSL(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int[] NSL = new int[n];
        for (int i = 0; i <n ; i++) {
            if(stack.isEmpty()){
                NSL[i] = -1;
            }else if(!stack.isEmpty() && arr[stack.peek()] < arr[i]){
                NSL[i] = stack.peek();
            }else if(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                    stack.pop();
                }
                if(stack.isEmpty()){
                    NSL[i] = -1;
                }else{
                    NSL[i] = stack.peek();
                }
            }
            stack.push(i);
        }
        return NSL;
    }

    public static int[] NSR(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int[] NSR = new int[n];

        for (int i = n-1; i >= 0 ; i--) {
            if(stack.isEmpty()){
                NSR[i] = 4;
            }else if(!stack.isEmpty() && arr[stack.peek()] < arr[i]){
                NSR[i] = stack.peek();
            }else if(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                    stack.pop();
                }
                if(stack.isEmpty()){
                    NSR[i] = 4;
                }else{
                    NSR[i] = stack.peek();
                }
            }
            stack.push(i);
        }
        return NSR;
    }

    public static int[] width(int[] NSL,int[] NSR){
        int n = NSL.length;
        int[] width = new int[n];

        for (int i = 0; i <n ; i++) {
            width[i] = NSR[i] - NSL[i] - 1;
        }
        return width;
    }

    public static int maxAreaHistogram(int[] arr){
        int max = Integer.MIN_VALUE;
        int n = arr.length;
        int[] NSL = NSL(arr);
        int[] NSR = NSR(arr);
        int[] width = width(NSL,NSR);


        for (int i = 0; i <n ; i++) {
            max = Math.max(max,arr[i]*width[i]);
        }
        return max;
    }

    public static int maxAreaBinaryRectangle(int[][] arr){
        int n = arr.length;
        int[] H = new int[n];
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <n ; j++) {
                if(arr[i][j] == 0){
                    H[j] = 0;
                }else {
                    H[j] = arr[i][j]+H[j];
                }
            }
            int temp = maxAreaHistogram(H);
            System.out.println("temp "+temp);
            max = Math.max(max,temp);
        }
        return max;
    }
}
