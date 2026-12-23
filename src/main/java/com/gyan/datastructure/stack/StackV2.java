package com.gyan.datastructure.stack;

import java.util.ArrayList;
import java.util.List;

public class StackV2 implements IStack<Integer>
{

    private List<Integer> stack = new ArrayList();

    @Override
    public void push(Integer key) throws StackOverflowException {
      stack.add(key);
    }

    @Override
    public Integer pop() throws StackUnderflowException {
        return stack.remove(stack.size()-1);
    }

    @Override
    public Integer peek() {
        return stack.get(stack.size()-1);
    }

    public boolean isEmpty(){
        return stack.size() == 0;
    }
}
