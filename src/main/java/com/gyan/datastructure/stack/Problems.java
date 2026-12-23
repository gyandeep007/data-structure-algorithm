package com.gyan.datastructure.stack;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class Problems {

    public static void pushAtBottom(Stack<Integer> stack,int key){
        if(stack.isEmpty()){
            stack.push(key);
            return;
        }
        int temp = stack.pop();
        pushAtBottom(stack,key);
        stack.push(temp);
    }

    public static void reverseStack(Stack<Integer> stack){
        if(stack.isEmpty())
            return;
        int temp = stack.pop();
        reverseStack(stack);
        pushAtBottom(stack,temp);
    }

    public static boolean matchParenthesis(String input) {
        Set<Character> parenthesisSet = new HashSet<>();
        HashMap<Character, Character> parenthesisMap = new HashMap<>();
        parenthesisMap.put(')', '(');
        parenthesisMap.put('[', ']');
        parenthesisMap.put('}', '}');
        parenthesisSet.addAll(parenthesisMap.values());

        Stack<Character> parenStack = new Stack<>();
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

    public static boolean isDuplicateParenthesis(String expression){
        Stack<Character> stack = new Stack<>();
        for (int i=0 ;i<expression.length();i++) {
            char c =expression.charAt(i);
            if(c == ')'){
                int count = 0;
                while ( stack.peek()!= '(')
                {
                    stack.pop();
                    count++;
                }

                if(count<1)
                    return true;
                else
                    stack.pop();
            }else{
                stack.push(c);
            }
        }
        return false;
    }
}
