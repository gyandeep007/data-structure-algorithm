package com.gyan.util;



public class ArrayUtil {

    public static <T>void swap(T[] t,int i,int j){
        T temp = t[i];
        t[i]  = t[j];
        t[j]  = temp;


    }
    public static void swap(char[] t,int i,int j){
        char temp = t[i];
        t[i]  = t[j];
        t[j]  = temp;


    }
    public static <T>void swap(int[] t,int i,int j){
        int temp = t[i];
        t[i]  = t[j];
        t[j]  = temp;


    }
    public static <T>void printArray(int[] arr){
        for (int t :arr) {
            System.out.print(t+"\t");
        }
        System.out.println();
    }
    public static <T>void printArray(boolean[] arr){
        for (boolean t :arr) {
            System.out.print(t+"\t");
        }
        System.out.println();
    }

    public static <T>void printArray(T[] arr){
        for (T t :arr) {
            System.out.print(t+"\t");
        }
    }
    public static <T>void printArray(T[] arr,int start,int end){
        for (int i = start;i<=end;i++) {
            System.out.print(arr[i]+"\t");
        }
    }

    public static void fill2DArray(int[][] arr, int val) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = val;
            }
        }
    }
    public static void fill2DArray(boolean[][] arr, boolean val) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = val;
            }
        }

    }

    public static void fill1DArray(int[] arr, int val) {
        for (int i = 0; i < arr.length; i++) {
                arr[i] = val;

        }
    }


}
