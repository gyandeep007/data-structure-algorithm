package com.gyan.datastructure.linkedlist.v1.singlelinkedlist;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve1T1() {
        Node head = createNode();
        printList(head);
       Node newHead= Problem.solve1V1(head,100);
        printList(newHead);

    }
    @Test
    void solve1T2() {
        Node head = createNode();
        printList(head);
        Node newHead= Problem.solve1V1(head,5);
        printList(newHead);

    }
    @Test
    void solve1T3() {
        Node head = createNode();
        printList(head);
        Node newHead= Problem.solve1V1(head,60);
        printList(newHead);

    }
    @Test
    void solve1T4() {
        Node head =null;
        printList(head);
        Node newHead= Problem.solve1V1(head,60);
        printList(newHead);

    }
    @Test
    void solve2V1() {
        Node head = createNode();
        Node mid = Problem.solve2V1(head);
        System.out.println(mid.getData());
    }


    @Test
    void solve2V2() {
        Node head = createNode();
        Node mid = Problem.solve2V1(head);
        System.out.println(mid.getData());
    }

    @Test
    void solve3() {
        Node head = createNode();
        Node mid = Problem.solve3(head,1);
        System.out.println(mid!=null?mid.getData():null);
    }

    @Test
    void solve3V1() {
        Node head = createNode();
        Node mid = Problem.solve3(head,3);
        System.out.println(mid!=null?mid.getData():null);
    }

    @Test
    void solve4T1() {
        Node head = createNode();
        printList(head);
        Node updatedHead = Problem.solve4(head);
       printList(updatedHead);
    }
    @Test
    void solve4T2() {
        Node head = new Node(5);
        printList(head);
        Node updatedHead = Problem.solve4(null);
        printList(updatedHead);
    }

    @Test
    void solve4V1() {
        Node head = createNode();
        printList(head);
        Node updatedHead = Problem.solve4(head);
        printList(updatedHead);
    }
    @Test
    void solve5() {
        Node node1 = new Node(10);
        Node node2 = new Node(10);
        Node node3 = new Node(20);
        Node node4 = new Node(30);
        Node node5 = new Node(30);
        Node node6 = new Node(30);
        Node node7 = new Node(30);
        node1.setNext(node2);
     //   node2.setNext(node3);
        node3.setNext(node4);
        node4.setNext(node5);
          node5.setNext(node6);
          node6.setNext(node7);
        printList(node1);
        Node updatedHead = Problem.solve5(node1);
        printList(node1);
    }

    @Test
    void solve6() {
        Node head = createNode();
        printList(head);
        Node reversedNode = Problem.solve6(head, 2);
        printList(reversedNode);

    }
    Node createNode(){
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        node1.setNext(node2);
        node2.setNext(node3);
        node3.setNext(node4);
        node4.setNext(node5);
        node5.setNext(node6);
        return node1;
    }

    public void printList(Node head){
        Node current = head;
        while (current != null){
            System.out.print(current.getData());
            if(current.getNext()!= null){
                System.out.print("-->");
            }
            current=current.getNext();
        }
        System.out.println();
    }


    @Test
    void solve7() {
        Node node1 = new Node(17);
        Node node2 = new Node(15);
        Node node3 = new Node(8);
        Node node4 = new Node(12);
        Node node5 = new Node(10);
        Node node6 = new Node(5);
        Node node7 = new Node(4);
        node1.setNext(node2);
        node2.setNext(node3);
        node3.setNext(node4);
        node4.setNext(node5);
        node5.setNext(node6);
        node6.setNext(node7);
        printList(node1);
        Node newHead = Problem.solve7(node1);
        printList(newHead);
    }

    @Test
    void solve8() {
      Node node1=new Node(5);
      Node node2=new Node(8);
      Node node3=new Node(7);
      Node node4=new Node(10);
      Node node5=new Node(12);
      Node node6=new Node(15);
      Node node7=new Node(9);
      node1.setNext(node2);
      node2.setNext(node3);
      node3.setNext(node4);
      node4.setNext(node5);
      node5.setNext(node6);
      node7.setNext(node4);

        Node node = Problem.solve8(node1, node7);
        System.out.println(node==null?null:node.getData());


    }

    @Test
    void swap() {
        Node node0 = new Node(0);
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        node0.setNext(node1);
       // node1.setNext(node2);
        //node2.setNext(node3);
        node3.setNext(node4);
        node4.setNext(node5);
        node5.setNext(node6);
        printList(node0);
        Node newHead = Problem.swap(node0);
        printList(newHead);

    }

    void print(Node head){
        while (head != null){
            System.out.print(head.getData()+"\t");
            head=head.getNext();
        }
    }

    @Test
    void add() {
        Node node1 = new Node(2);
        Node node2 = new Node(4);
        Node node3 = new Node(7);
        Node node4 = new Node(1);
        node1.setNext(node2);;
        node2.setNext(node3);
        node3.setNext(node4);

        Node node11 = new Node(9);
        Node node22 = new Node(4);
        Node node33 = new Node(5);
        node11.setNext(node22);
        node22.setNext(node33);

        LinkedList.printListV1(node1);
        LinkedList.printListV1(node11);
        Node adder = Problem.add(node1,node11);
        LinkedList.printListV1(adder);

    }

    @Test
    void copyWithRandomPointer() {
        Node node1 = new Node(1);

        Node node2 = new Node(2);
        Node node3 = new Node(3);
        node1.setNext(node2);
        node1.setRandom(node3);
        node2.setNext(node3);
        node3.setRandom(node2);
        Node newHead = Problem.copyWithRandomPointer(node1);
        System.out.println(newHead.getRandom());
    }

    @Test
    void testSolve6() {
    }

    @Test
    void solve1V1() {
    }

    @Test
    void solve9() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
      node1.setNext(node2);
      node2.setNext(node3);
      LinkedList.printListV1(node1);
        System.out.println();
       Node result = Problem.solve9(node1,1);
        LinkedList.printListV1(result);

    }

    @Test
    void listTest(){
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        System.out.println(list);
        list.remove(Integer.valueOf(2));
        System.out.println(list);
    }

    @Test
    void testSwap() {
    }
}
