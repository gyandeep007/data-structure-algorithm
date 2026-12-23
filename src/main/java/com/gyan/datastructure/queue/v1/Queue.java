package com.gyan.datastructure.queue.v1;

public interface Queue {
    void enqueue(int key);
    int dequeue();
    int getFront();
    int getRear();
    int siz();
    boolean isEmpty();
}
