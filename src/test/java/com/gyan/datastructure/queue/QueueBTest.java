package com.gyan.datastructure.queue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueBTest {

    @Test
    void enqueue() throws QueueUnderflowException {
        QueueB queueB = new QueueB();
        queueB.enqueue(30);
        queueB.enqueue(20);
        queueB.enqueue(40);
        System.out.println(queueB.dequeue());
        while (!queueB.isEmpty())
            System.out.println(queueB.dequeue());
    }
}
