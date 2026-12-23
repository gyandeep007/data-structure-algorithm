package com.gyan.datastructure.queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueProblem {

    public static void firstNonRepeatingCharacter(String str){
        int[] freq = new int[25];
        Queue<Character> queue = new LinkedList<Character>();
        for (int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            queue.add(ch);
            freq[ch-'a']++;

            while (!queue.isEmpty() && freq[queue.peek()-'a']>1){
                queue.remove();
            }
            if(queue.isEmpty())
                System.out.println(-1);
            else
                System.out.println(queue.peek());
        }
    }

    //interleaves two halves of a queue
    public static void solve(Queue<Integer> queue){
        int n = queue.size()/2;
        Queue<Integer> aux = new LinkedList<>();
        int i=0;
        while (i<n){
            aux.add(queue.remove());
            i++;
        }

        while (!aux.isEmpty()){
            queue.add(aux.remove());
            queue.add(queue.remove());
        }
        System.out.println(queue);
    }

    //reverse a queue
    public static void reverse(Queue<Integer> queue) {
       if(queue.size()==1)
           return;

       int temp = queue.remove();
       reverse(queue);
      queue.add(temp);
    }
    public static void reverseV1(Queue<Integer> queue) {
       Stack<Integer> stack = new Stack<>();
       while (!queue.isEmpty()){
           stack.push(queue.remove());
       }
       while (!stack.isEmpty()){
           queue.add(stack.pop());
       }
    }

    public static void insertFirst(Queue<Integer> queue,int key){
        if(queue.isEmpty())
            queue.add(key);

        int temp = queue.remove();
        insertFirst(queue,key);
        queue.add(temp);
    }
    //reverse first k character of queue
    public static void reverseQueue(Queue<Integer> queue,int k){
        Stack<Integer> stack = new Stack<>();
        for(int i=1;i<=queue.size()-k;i++){
            queue.add(queue.poll());
        }
        for(int i=1;i<=k;i++){
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()){
            queue.add(stack.pop());
        }
    }
}
