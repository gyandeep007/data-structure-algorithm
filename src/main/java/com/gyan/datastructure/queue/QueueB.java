package com.gyan.datastructure.queue;

public class QueueB {

    Node front;
    Node end;
    int count = 0;

    public QueueB(){
        front = null;
        end = null;
        count=0;
    }

    public void enqueue(int key){
        Node node = new Node(key);
        if(end == null)
            front = node;
        else
            end.next = node;

        end = node;
        count++;
    }

    public int dequeue() throws QueueUnderflowException{
        if(isEmpty())
            throw new QueueUnderflowException("queue is empty");
        Node temp = front;
        if(front == end)
            front = end = null;
        else
            front = front.next;

        count--;
        temp.next=null;
        return temp.data;
    }
    public boolean isEmpty(){
        return front == null;
    }

    private static class Node{
        int data;
        Node next;

        public Node(int key){
            this.data = key;
        }
    }
}
