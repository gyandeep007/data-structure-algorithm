package com.gyan.datastructure.queue;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.*;

class QueueProblemTest {

    @Test
    void firstNonRepeatingCharacter() {
        String str = "aabccxb";
        QueueProblem.firstNonRepeatingCharacter(str);
    }

    @Test
    void solve() {
        Queue<Integer> queue = new LinkedList<Integer>();
        for (int i=0;i<10;i++)
            queue.add(i+1);

        QueueProblem.solve(queue);
    }

    @Test
    void reverse() {
        Queue<Integer> queue = new LinkedList<Integer>();
        for (int i=0;i<10;i++)
            queue.add(i+1);

        QueueProblem.reverse(queue);
        System.out.println(queue);
    }
    @Test
    void reverseV1() {
        Queue<Integer> queue = new LinkedList<Integer>();
        for (int i=0;i<10;i++)
            queue.add(i+1);

        QueueProblem.reverseV1(queue);
        System.out.println(queue);
    }

    @Test
    void reverseQueue() {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        queue.add(5);
        queue.add(6);
        queue.add(4);
        System.out.println(queue);
        QueueProblem.reverseQueue(queue,3);
        System.out.println(queue);
    }
}
