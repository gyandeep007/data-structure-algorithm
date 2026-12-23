package com.gyan.algorithm.stack;

import java.util.Stack;

public class LongestValidParenthesis {

    public static int solve1(String input){
        int maxLength= 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        int open=0;
        for (char c:input.toCharArray()){
            if(c=='('){
                stack.push(0);
                open++;
            }else{
                if(open>0){
                    int child = stack.pop()+2;
                    int parent = stack.pop()+child;
                    stack.push(parent);
                    maxLength=Math.max(parent,maxLength);
                    open--;
                }else {
                    stack.push(0);
                    open=0;
                }
            }
        }
        return maxLength;
    }
}
