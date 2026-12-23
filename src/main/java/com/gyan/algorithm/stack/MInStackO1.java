package com.gyan.algorithm.stack;

import java.util.Stack;

public class MInStackO1 {

    public int min = -1;
    public Stack<Integer> stack = new Stack<>();


    public void push(int i){
        if(stack.isEmpty()){
            stack.push(i);
            min = i;
        }else{
            int temp = 0;
            if(i < min){
                temp = 2*i - min;
                stack.push(temp);
                min = i;
            }else{
                stack.push(i);
            }
        }
    }

    public int pop(){
        if(stack.isEmpty()){
            return -1;
        }

        if(stack.peek() >= min){
            return stack.pop();
        }else{
            int temp = stack.pop();
            int result  = 2*min - temp;
            temp = result -min+temp;
            min =result;
            return temp;
        }
    }
}
