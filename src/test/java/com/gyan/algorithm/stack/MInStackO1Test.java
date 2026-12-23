package com.gyan.algorithm.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MInStackO1Test {

    MInStackO1 mInStackO1 = new MInStackO1();
    @Test
    void push() {
        mInStackO1.push(18);
        mInStackO1.push(19);
        mInStackO1.push(29);
        mInStackO1.push(15);
        mInStackO1.push(16);
    }

    @Test
    void pop() {
        mInStackO1.pop();
        mInStackO1.pop();
        mInStackO1.pop();
        mInStackO1.pop();
        mInStackO1.pop();
    }

    @Test
    void testMinStack01(){
        push();
        pop();
    }
}
