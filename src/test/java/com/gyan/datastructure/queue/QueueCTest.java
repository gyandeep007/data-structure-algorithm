package com.gyan.datastructure.queue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueCTest {

    @Test
    void enqueue() {
        QueueC queue = new QueueC();
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        while (!queue.isEmpty())
            System.out.println(queue.dequeue());
    }
}
