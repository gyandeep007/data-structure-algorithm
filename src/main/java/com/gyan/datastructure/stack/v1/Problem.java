package com.gyan.datastructure.stack.v1;

import java.util.*;
import java.util.Stack;

public class  Problem {
    public static boolean matchParenthesis(String input) {
        HashMap<Character, Character> parenthesisMap = new HashMap<>();
        parenthesisMap.put(')', '(');
        parenthesisMap.put(']', '[');
        parenthesisMap.put('}', '{');
        Set<Character> parenthesisSet = new HashSet<>(parenthesisMap.values());

        java.util.Stack<Character> parenStack = new Stack<>();
        try {
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (parenthesisSet.contains(ch)) {
                    parenStack.push(ch);
                }
                if (parenthesisMap.containsKey(ch)) {
                    char lastParam = parenStack.pop();
                    if (lastParam != parenthesisMap.get(ch))
                        return false;

                }
            }
            return parenStack.isEmpty();
        } catch (Exception e) {

        }
        return false;
    }

    //balance parenthesis another way
    public static boolean solve1(String expression){
        Stack<Character> stack = new Stack<>();



        for (int i = 0; i <expression.length() ; i++) {
            char ch = expression.charAt(i);

            if(ch == '(' || ch=='{'||ch=='['){
                stack.push(ch);
            }else if(!matching(stack.peek().charValue(),ch)) {
              return false;
            }else {
                stack.pop();
            }
        }
        return stack.isEmpty();
    }
    //wap to find nearest greater to right
    public static int[] ngr(int[] arr,int n){
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int[] ngr = new int[n];
        for (int i = n-1; i >=0 ; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i])
                stack.pop();
            ngr[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return ngr;
    }
    //wap to find nearest greater to left
    public static int[] ngl(int[] arr,int n){
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int[] ngl = new int[n];
        for (int i = 0; i < n ; i++) {
            while (!stack.isEmpty() && stack.peek() <= arr[i])
                stack.pop();
            ngl[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return ngl;
    }
    //wap to find nearest smaller to right
    public static int[] nsr(int[] arr,int n){
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int[] nsr = new int[n];
        for (int i = n-1; i >=0 ; i--) {
            while (!stack.isEmpty() && stack.peek()>=arr[i])
                stack.pop();
            nsr[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return nsr;
    }
    //wap to find nearest smaller to left
    public static int[] nsl(int[] arr,int n){
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int[] nsl = new int[n];
        for (int i = 0; i <n ; i++) {
            while (!stack.isEmpty() && stack.peek()>=arr[i])
                stack.pop();
            nsl[i] = stack.isEmpty()?-1:stack.peek();
            stack.push(arr[i]);
        }
        return nsl;
    }
    //below function is used to find nsl for histogram problem
    public static int[] nslV1(int[] arr,int n){
        ArrayDeque<Pair> stack = new ArrayDeque<>();
        int[] nsl = new int[n];
        for (int i = 0; i <n ; i++) {
            while (!stack.isEmpty() && stack.peek().first>=arr[i])
                stack.pop();
            nsl[i] = stack.isEmpty()?-1:stack.peek().second;
            stack.push(Pair.of(arr[i],i));
        }
        return nsl;
    }
    //below function is used to find nsr for histogram problem
    public static int[] nsrV1(int[] arr,int n){
        ArrayDeque<Pair> stack = new ArrayDeque<>();
        int[] nsr = new int[n];
        for (int i = n-1; i >=0 ; i--) {
            while (!stack.isEmpty() && stack.peek().first>=arr[i])
                stack.pop();
            nsr[i] = stack.isEmpty()?n:stack.peek().second;
            stack.push(Pair.of(arr[i],i));
        }
        return nsr;
    }

    //stock span problem
    public static int[] solve2(int[] arr,int n){
        ArrayDeque<Pair> stack = new ArrayDeque<>();
        int[] output = new int[n];
        for (int i = 0; i <n ; i++) {

            while (!stack.isEmpty() && stack.peek().first <= arr[i])
                stack.pop();
            output[i] = stack.isEmpty()?i-0+1 :(i-stack.peek().second);
            stack.push(new Pair(arr[i],i ));
        }
        return output;
    }

    //maximum area histogram
    public static int solve3(int[] arr,int n){
        int[] nsl = nslV1(arr,n);
        int[] nsr = nsrV1(arr,n);


        int[] area = new int[n];
        int maxArea = Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
            area[i] = (nsr[i]-nsl[i]-1)*arr[i];
            maxArea = Math.max(maxArea,area[i]);
        }
        return maxArea;
    }

    //Maximum size rectangle binary sub-matrix with all 1s
    public static int solve4(int[][] matrix,int n){
        int[] next = matrix[0];
        int maxArea = solve3(next,n);
        for (int i = 1; i <n ; i++) {
            for (int j = 0; j <n ; j++) {
                next[j] = matrix[i][j]==0?0:matrix[i][j]+next[j];
            }
            maxArea = Math.max(maxArea,solve3(next,n));
        }
        return maxArea;
    }
    //rain water trapping
    public static int solve5(int[] arr,int n){
        int[] greaterToLeft = greaterToLeft(arr,n);
        int[] greaterToRight = greaterToRight(arr,n);

        int sum = 0;
        for (int i = 0; i <n ; i++) {
        sum=sum+Math.min(greaterToLeft[i],greaterToRight[i])-arr[i];
        }
        return sum;
    }

    private static int[] greaterToRight(int[] arr, int n) {
        int[] greaterToRight = new int[n];
        greaterToRight[n-1] = arr[n-1];
        for (int i = n-2; i >= 0; i--) {
            greaterToRight[i] = Math.max(greaterToRight[i+1],arr[i]);
        }
        return greaterToRight;
    }

    private static int[] greaterToLeft(int[] arr, int n) {
        int[] greaterToLeft = new int[n];
        greaterToLeft[0] = arr[0];
        for (int i = 1; i <n ; i++) {
            greaterToLeft[i] = Math.max(greaterToLeft[i-1],arr[i]);
        }
        return greaterToLeft;
    }

    private static boolean matching(char a, char b) {
        return ((a == '(' && b == ')') ||
                (a == '{' && b == '}') ||
                (a == '[' && b == ']') );
    }

    //max area rectangle in histogram
    //O(n) time and O(n) space
    public static int solve10(int[] arr){
        int n = arr.length;
        int maxArea = Integer.MIN_VALUE;
        int MAX_RIGHT= arr.length;
        int MIN_LEFT =-1;
        Stack<Integer> stack = new Stack<>();
        for (int i=0;i<n;i++){
            if(stack.isEmpty() || arr[i]> arr[stack.peek()]){
                stack.push(i);
            }else{
                while (!stack.isEmpty() && arr[stack.peek()]>=arr[i]){
                    int prevBuilding = stack.pop();
                    int rightMax = i;
                    int leftMax = stack.isEmpty()?MIN_LEFT:stack.peek();
                    int area = (rightMax-leftMax-1)*arr[prevBuilding];
                    maxArea = Math.max(maxArea,area);
                }
                stack.push(i);
            }

        }

        while (!stack.isEmpty() && arr[stack.peek()]>=0){
            int prevBuilding = stack.pop();
            int rightMax = MAX_RIGHT;
            int leftMax = stack.isEmpty()?MIN_LEFT:stack.peek();
            int area = (rightMax-leftMax-1)*arr[prevBuilding];
            maxArea = Math.max(maxArea,area);
        }
        return maxArea;

    }
    public static int solve10V1(int[] arr){
        int n = arr.length;
        int maxArea = 0;

        int MIN_LEFT =-1;
        Stack<Integer> stack = new Stack<>();
        for (int i=0;i<=n;i++){
              int currentHeight = i==n?0:arr[i];
                while (!stack.isEmpty() && currentHeight < arr[stack.peek()]){
                    int prevBuilding = stack.pop();
                    int rightMax = i;
                    int leftMax = stack.isEmpty()?MIN_LEFT:stack.peek();
                    int area = (rightMax-leftMax-1)*arr[prevBuilding];
                    maxArea = Math.max(maxArea,area);
                }
                stack.push(i);


        }


        return maxArea;

    }

    //parenthesis score
    public static int solve11(String s){
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        for (char c:s.toCharArray()){
            if(c == '('){
                stack.push(0);
            }else{
                int last = stack.pop();
                if(last == 0)
                    last=1;
                else
                   last*=2;

                int parent = stack.peek()+last;
                stack.pop();
                stack.push(parent);
            }
        }
        return stack.pop();
    }

    static class Pair{
        int first;
        int second;

        public Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
        static Pair of(int first,int second){
            return new Pair(first,second);
        }
    }

    public static int maximalRectangle(char[][] matrix) {
        int[] next = new int[matrix[0].length];
        int maxArea = Integer.MIN_VALUE;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                if(matrix[i][j] == '1'){
                    next[j]+=1;
                }
                if(matrix[i][j] == '0'){
                    next[j]=0;
                }
            }
            maxArea = Math.max(maxArea,getMaxArea(next));
        }
        return maxArea;
    }

    public static int getMaxArea(int[] heights){
        int n = heights.length;
        int MIN_LEFT = -1;
        int MIN_RIGHT = n;
        int maxArea = Integer.MIN_VALUE;
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for(int current=0;current<n;current++){
            while(!stack.isEmpty() && heights[current]<=heights[stack.peek()]){
                int building = stack.pop();
                int right = current;
                int left = stack.isEmpty()?MIN_LEFT:stack.peek();
                maxArea = Math.max(maxArea,(right-left-1)*heights[building]);
            }
            stack.push(current);
        }
        while(!stack.isEmpty() && heights[stack.peek()]>0){
            int building = stack.pop();
            int right = MIN_RIGHT;
            int left = stack.isEmpty()?MIN_LEFT:stack.peek();
            maxArea = Math.max(maxArea,(right-left-1)*heights[building]);
        }
        return maxArea;
    }
}
