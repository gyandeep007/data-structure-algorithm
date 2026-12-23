package com.gyan.algorithm.stack;

import com.gyan.algorithm.AlgorithmUtil;

import java.util.Stack;

public class NearestNeighbour {

    //NGR - Nearest greater to right - next largest element brute force approach
    public static int[] solve1(int[] arr) {
        int[] ngr = new int[arr.length];
        for (int i = 0; i < arr.length ; i++) {
            int j;
            for ( j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                   ngr[i] = arr[j];
                    break;
                }
            }
            if(j==arr.length){
                ngr[i] = -1;
            }
        }
        return ngr;
    }

    //NGR using stack
    public static String solve2(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        int lastIndex = arr.length - 1;
        for (int i = lastIndex; i >= 0; i--) {
            while (!stack.isEmpty() && arr[i] >= stack.peek()) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                sb.append(-1);
            } else {
                sb.append(stack.peek());
            }
            if (i > 0) {
                sb.append(",");
            }
            stack.push(arr[i]);
        }
        return sb.reverse().toString();
    }

    public static int[] solve2V1(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] ngr = new int[arr.length];
        int lastIndex = arr.length - 1;
        for (int i = lastIndex; i >= 0; i--) {
            while (!stack.isEmpty() && arr[i] >= stack.peek()) {
                stack.pop();
            }
            ngr[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return ngr;
    }

     // nearest greater to left
    public static String solve3(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[i] > stack.peek()) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                sb.append(-1);
            } else {
                sb.append(stack.peek());
            }
            stack.push(arr[i]);
            if (i < arr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public static int[] solve3V1(int[] arr){
        int n = arr.length;
        int[] ngl = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <n ; i++) {
            while (!stack.isEmpty() && arr[i]>=stack.peek())
                stack.pop();
            ngl[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return ngl;
    }
    //nearest smaller to left
    public static String solve4(int[] arr) {
        Stack<Integer> stack = new Stack();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (stack.isEmpty()) {
                result.append(-1);
            } else if (!stack.isEmpty() && stack.peek() <= arr[i]) {
                result.append(stack.peek());
            } else if (!stack.isEmpty() && stack.peek() >= arr[i]) {
                while (!stack.isEmpty() && stack.peek() >= arr[i]) {
                    stack.pop();
                }
                if (stack.isEmpty()) {
                    result.append(-1);
                } else {
                    result.append(stack.peek());
                }
            }
            stack.push(arr[i]);
            if (i < arr.length - 1) {
                result.append(",");
            }
        }
        return result.toString();
    }

    public static int[] solve4V1(int[] arr) {
        int n = arr.length;
        int[] nsl = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <n ; i++) {
            while (!stack.isEmpty() && arr[i]<=stack.peek())
                stack.pop();
            nsl[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return nsl;
    }

    //Nearest smaller to right
    public static String solve5(int[] arr){
        Stack<Integer> stack = new Stack();
        StringBuilder result = new StringBuilder();

        for (int i = arr.length-1; i >=0 ; i--) {
            if(stack.isEmpty()){
                result.append(-1);
            }else if(!stack.isEmpty() && stack.peek()<arr[i]){
                result.append(stack.peek());
            }else if(!stack.isEmpty() && stack.peek() > arr[i]){
                while (!stack.isEmpty() && stack.peek() > arr[i]){
                    stack.pop();
                }
                if(stack.isEmpty()){
                    result.append(-1);
                }else {
                    result.append(stack.peek());
                }
            }
            stack.push(arr[i]);
            if(i != 0){
                result.append(",");
            }
        }
        return result.reverse().toString();
    }

    public static int[] solve5V1(int[] arr){
        int n = arr.length;
        int[] nsr = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = n-1; i >=0 ; i--) {
            while (!stack.isEmpty() && arr[i]<=stack.peek())
                stack.pop();
            nsr[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return nsr;
    }

    //Stock span problem - given an array of stock price calculate the consecutive
    // smaller or equal price for each day
     public static int[] solve6(int[] stocks){
        int n = stocks.length;
        //we will store the index of nearest greater of left side
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[n];
        int[] NGL = new int[n];
        // find nearest greater to left and store the index
        for(int i=0;i<n;i++){
            if(stack.isEmpty()){
                NGL[i] = -1;
            }else if(!stack.isEmpty() && stocks[stack.peek()]>stocks[i]){
                NGL[i] = stack.peek();
            }else if(!stack.isEmpty() && stocks[stack.peek()] < stocks[i]){
                while (!stack.isEmpty() && stocks[stack.peek()] < stocks[i]){
                    stack.pop();
                }
                if(stack.isEmpty()){
                    NGL[i] = -1;
                }else {
                    NGL[i] = stack.peek();
                }
            }
            stack.push(i);
        }
         AlgorithmUtil.printArray(NGL);
        //calculate consecutive smaller or equal stock price for each day
         for (int i = 0; i <n ; i++) {
             if(NGL[i] == -1){
                 result[i] = 1;
                 continue;
             }
             result[i] = i-NGL[i];
         }
         return result;
     }


    public static int[] solve6V1(int[] stocks){
        int n = stocks.length;
        //we will store the index of nearest greater of left side
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[n];
        int[] NGL = new int[n];
        // find nearest greater to left and store the index
        for (int i = 0; i <n ; i++) {
            while (!stack.isEmpty() && stocks[i] > stocks[stack.peek()]){
                stack.pop();
            }
            NGL[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(i);
        }
        AlgorithmUtil.printArray(NGL);
        //calculate consecutive smaller or equal stock price for each day
        for (int i = 0; i <n ; i++) {
            if(NGL[i] == -1){
                result[i] = 1;
                continue;
            }
            result[i] = i-NGL[i];
        }
        return result;
    }
}
