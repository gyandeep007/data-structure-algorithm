package com.gyan.datastructure.queue;

import java.util.Stack;

public class QueueC {
    private Stack<Integer> s1 = new Stack<>();
    private Stack<Integer> s2 = new Stack<>();

    public void enqueue(int key){
        if(s1.isEmpty())
            s1.push(key);
        else{
            while (!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(key);
            while (!s2.isEmpty()){
                s1.push(s2.pop());
            }

        }
    }
    public int dequeue(){
        if(s1.isEmpty())
            throw new RuntimeException("stack is empty");
        return s1.pop();
    }

    public boolean isEmpty(){
        return s1.isEmpty();
    }
}
