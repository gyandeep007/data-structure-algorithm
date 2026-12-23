package com.gyan.datastructure.stack;

public class MinStackV1 {

    java.util.Stack<Integer> stack = new java.util.Stack();
    int minElement;


    public int getMinElement() throws Exception{
        if(stack.isEmpty()){
            throw new StackUnderflowException("stack is empty");
        }

        return minElement;
    }

    public void push(int element){

        if(stack.isEmpty()){
            minElement = element;
            stack.push(element);
        }else {
            if(element >= minElement){
                stack.push(element);
            }else{
                stack.push(2*element-minElement);
                minElement = element;
            }
        }

    }

    public int pop() throws Exception{
        if(stack.isEmpty()){
            throw new StackUnderflowException("stack is empty");
        }

        int y = stack.pop();

        if(y > minElement){
            return y;
        }else{
            int x = minElement;
            minElement = 2*x-y;
            return x;
        }
    }

}
