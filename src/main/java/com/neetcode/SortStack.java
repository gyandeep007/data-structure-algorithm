package com.neetcode;

import java.util.Stack;

public class SortStack {

    public static void solve(Stack<Integer> stack){
      if(stack.isEmpty() || stack.size()==1){
          return;
      }

      int top = stack.pop();
      solve(stack);
      if(stack.peek()<top){
          stack.push(top);
      }else{
          int currentTop = stack.pop();
          stack.push(top);
          stack.push(currentTop);
      }
    }
}
