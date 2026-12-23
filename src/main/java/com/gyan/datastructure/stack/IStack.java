package com.gyan.datastructure.stack;

public interface IStack <T>{
    void push(T t) throws StackOverflowException;
    T pop() throws StackUnderflowException;
    T peek();

}
