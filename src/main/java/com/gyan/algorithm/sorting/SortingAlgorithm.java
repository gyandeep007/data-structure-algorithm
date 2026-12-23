package com.gyan.algorithm.sorting;

import com.gyan.datastructure.linkedlist.SingleLinkedList;
import com.gyan.util.ArrayUtil;

import java.util.Arrays;
import java.util.Comparator;

public class SortingAlgorithm {
    // the order we follow is ascending order
    // program to demonstrate selection sort
    public static void selectionSort(int[] elements){
        for (int i = 0; i < elements.length ; i++) {
            for (int j = i+1; j < elements.length ; j++) {
                if(elements[i]>elements[j]){
                    SortingUtil.swap(elements,i,j);
                }

            }
            System.out.println("\n"+i+"-iteration");
            SortingUtil.printArray(elements);
        }
    }
    // program to demonstrate Bubble sort
    public static void bubbleSort(int[] elements){
        int n = elements.length;
        boolean swap =false;
        for (int i=0;i<n-1;i++) {
            swap = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (elements[j] > elements[j + 1]) {
                    ArrayUtil.swap(elements, j, j + 1);
                    swap = true;
                }
            }
            System.out.println("\n"+i+"-iteration");
            SortingUtil.printArray(elements);
            if(!swap) {
                System.out.println("breaking after index"+i);
                break;
            }

        }
    }

    public static <T>void bubbleSort(T[] arr, Comparator<T> comparator){

        int n = arr.length;
        for (int i = 0; i <n-1 ; i++) {
            boolean swap = false;
            for (int j = 0; j <n-1-i ; j++) {
                if(comparator.compare(arr[j],arr[j+1])>0){
                    ArrayUtil.swap(arr,j,j+1);
                    swap=true;
                }
            }
            if(!swap){
                break;
            }
        }
    }
    // program to demonstrate insertion sort
    public static void insertionSort(int[] elements){
        // we are assuming 1 element is already sorted that's why i start with 1
        for (int i = 1; i < elements.length; i++) {
            for (int j = i;  j>0 ; j--) {
                if(elements[j-1] > elements[j]){
                    SortingUtil.swap(elements,j,j-1);
                }else{
                    break;
                }
            }
            System.out.println("\n"+(i+1)+"-iteration");
            SortingUtil.printArray(elements);
        }
    }



    public static void modifiedInsertionSort(int[] elements,int startIndex,int increment){
        for (int i = startIndex+increment; i <elements.length ; i=i+increment) {
            for (int j = i; j >=increment ; j=j-increment) {
                if(elements[j-increment] > elements[j]){
                    SortingUtil.swap(elements,j-increment,j);
                }else{
                    break;
                }
            }
        }
        SortingUtil.printArray(elements);
    }

    public static void shellSort(int[] elements){
       int increment = elements.length/2;
       while (increment >= 1){
           System.out.println("\n for increment-"+increment+"\n");
           for (int startIndex = 0; startIndex <increment ; startIndex++) {
               modifiedInsertionSort(elements,startIndex,increment);
           }
           increment = increment/2;
       }
    }

    public static void mergeSort(int[] elements,int start,int end){
        if(start == end){
           return ;
        }
        int mid  = start+(end-start)/2;
        mergeSort(elements,start,mid);
        mergeSort(elements,mid+1,end);
         mergeSortedArray(elements,start,mid,end);
    }
    public static void mergeSortedArray(int[] elements,int start,int mid,int end){
      int lLength = mid-start+1;
      int rLength = end-mid;
      int[] left = new int[lLength];
      int[] right = new int[rLength];

        for (int i =0; i <lLength ; i++) {
            left[i] = elements[start+i];
        }

        for (int i =0; i <rLength ; i++) {
            right[i] = elements[mid+1+i];
        }
        int k=start;
        int l=0,r=0;
        while (l<lLength && r < rLength ){
            if(left[l] < right[r]){
                elements[k++] = left[l++];
            }else{
                elements[k++] = right[r++];
            }
        }
        while (l<lLength){
            elements[k++] = left[l++];
        }
        while (r<rLength){
            elements[k++] = right[r++];
        }
    }
    public static void quickSort(int[] elements ,int start,int end){
        if(start >= end){
            return;
        }
        int partition = partition(elements,start,end);
        quickSort(elements,start,partition-1);
        quickSort(elements,partition+1,end);
    }
    public static int partition(int[] elements,int start,int end){
        int pivot = elements[start];
        int l = start;
        int h = end;
        while (l < h){
            while (elements[l] <= pivot && l < h){
                l++;
            }
            while (elements[h]>pivot){
                h--;
            }
            if(l<h){
                SortingUtil.swap(elements,l,h);

            }
        }
        SortingUtil.swap(elements,start,h);
        SortingUtil.printArray(elements);
        return h;
    }
    public static void main(String[]  args) {
        int[] elements = SortingUtil.getElements();
       // int[] list1 = {5,4,6,2,1,10,7,3,8,9};
       // int[] list2 = {3,7,8,9,10};
        SortingUtil.printArray(elements);
        System.out.println("\nSorting started\n");
    //    mergeSort(elements,0,elements.length-1);
        quickSort(elements,0,9);
        SortingUtil.printArray(elements);


    }

    private static Node getNode() {
        Node node1 = new Node(4);
        Node node2 = new Node(5);
        Node node3 = new Node(6);
        Node node4 = new Node(2);
        Node node5 = new Node(1);
        Node node6 = new Node(7);
        Node node7 = new Node(10);
        Node node8 = new Node(3);
        Node node9 = new Node(8);
        Node node10 = new Node(9);
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node6;
        node6.next = node7;
        node7.next = node8;
        node8.next = node9;
        node9.next = node10;
        return node1;
    }

    public static void printList(Node head){
        Node current = head;

        while (current != null){
            System.out.print(current.key+"\t");
            current = current.next;
        }
    }
    // sorting a Linked list
    public static void sortLinkedList(Node head){
        Node current = head.next;
        Node prev = current;
        while (current != null){
            Node temp = head;
            Node prevTemp = null;
            while (temp.key < current.key && temp != current){
                prevTemp = temp;
                temp = temp.next;
            }
            if(temp == current){
                prev = current;
                current = current.next;
                continue;

            }
            prev.next = current.next;
            if(prevTemp == null){
                current.next=temp;
                head = current;
            }else{
                current.next = temp;
                prevTemp.next =current;
            }


            current =prev;
        }
        printList(head);
    }
}
