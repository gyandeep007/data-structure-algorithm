package com.gyan.algorithm.stack;

import java.util.Stack;

public class MinStack<T extends Comparable> {

    Stack<T> mainStack = new Stack<>();
    Stack<T> minStack = new Stack<>();


    public void push(T t){

        if(mainStack.isEmpty()){
           mainStack.push(t);
           minStack.push(t);
        }else{
            mainStack.push(t);
            T temp = t.compareTo(minStack.peek())<1?t:minStack.peek();
            minStack.push(temp);
        }
    }

    public T pop(){
        minStack.pop();
        return mainStack.pop();
    }

    public T getMin(){
        return minStack.peek();
    }

    public Stack<T> getMainStack() {
        return mainStack;
    }

    public Stack<T> getMinStack() {
        return minStack;
    }
}
