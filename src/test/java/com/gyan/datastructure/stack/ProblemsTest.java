package com.gyan.datastructure.stack;

import com.gyan.datastructure.graph.practice.unweighted.Graph;
import org.junit.jupiter.api.Test;
import java.util.Stack;
import static org.junit.jupiter.api.Assertions.*;

class ProblemsTest {

    @Test
    void pushAtBottom() {
        Stack<Integer> stack = new Stack<>();
                stack.push(20);
                stack.push(30);
                stack.push(40);
        System.out.println(stack);
                Problems.pushAtBottom(stack,50);
        System.out.println(stack);
    }

    @Test
    void reverseStack() {
        Stack<Integer> stack = new Stack<>();
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println(stack);
        Problems.reverseStack(stack);
        System.out.println(stack);
    }

    @Test
    void isDuplicateParenthesis() {
        String exp = "((a+b))";
        assertEquals(true,Problems.isDuplicateParenthesis(exp));
        assertEquals(false,Problems.isDuplicateParenthesis("(a+b)"));
    }
}
