package com.gyan.problemsolving.array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

class ArrayProblemTest {
 @Test
    void solve6(){
     int[] arr = {3,5,-4,8,11,1,-1,6};
     int target = 10;
     System.out.println(ArrayProblem.solve6(arr,arr.length,target));
 }

 @Test
 void solve8() {
  int[] arr = {3,5,-4,8,11,1,-1,6};
  int target = 10;
  int[] result = ArrayProblem.solve8(arr, target);
  System.out.println("start index :"+result[0]);
  System.out.println("End index :"+result[1]);
 }

 @Test
 void solve8V1() {
  int[] arr = {3,5,-4,8,11,1,-1,6};
  int target = 10;
  int[] result = ArrayProblem.solve8V1(arr, target);
  System.out.println("start index :"+result[0]);
  System.out.println("End index :"+result[1]);
 }

 @Test
 void solve9() {
  int[] arr1 = {5,1,22,25,6,-1,8,10};
  int[] arr2 = {1,6,-1,10};
  System.out.println(ArrayProblem.solve9(arr1,arr2));
 }

 @Test
 void solve10() {
  String[][] competitions = {
          {"html","c#"},
          {"c#","python"},
          {"python","html"}
  };
  int[] result = {0,0,1};
  System.out.println(ArrayProblem.solve10(competitions,result));
 }

 @Test
 void solve11T1() {
  int[] arr = {5,7,1,1,2,3,22};
  Assertions.assertEquals(20,ArrayProblem.solve11(arr));
 }
 @Test
 void solve11T2() {
  int[] arr = {1,2,3};
  Assertions.assertEquals(7,ArrayProblem.solve11(arr));
 }

 @Test
 void solve12() {
  int[] arr = {3,2,1,2,6};
  System.out.println(ArrayProblem.solve12(arr));
  Assertions.assertEquals(17,ArrayProblem.solve12(arr));
 }


 @Test
 void solve13() {
  int[] arr = {1,2,3,3,4,0,10,6,5,-1,-3,2,3};
  System.out.println(ArrayProblem.solve13(arr));
 }

    @Test
    void singleCycleCheck() {
 // int[] arr = {2,3,1,-4,-4,2};
  int[] arr = {2,-1,1,2,2};
  boolean[] visited = new boolean[arr.length];
     System.out.println(ArrayProblem.singleCycleCheck(arr,0,visited,arr.length));
    }

    @Test
    void fourSum() {
     int[] arr = {
             1000000000,1000000000,1000000000,1000000000 };
     //int[] arr = {1,0,-1,0,-2,2 };
     List<List<Integer>> lists = ArrayProblem.fourSum(arr, -294967296);
     for (List<Integer> item:lists)
      System.out.println(item);
    }

 @Test
 void longestRange() {
  int[] arr = {1,11,3,0,15,5,2,4,10,7,12,6};
  System.out.println(ArrayProblem.longestRange(arr));
 }
 @Test
 void solve14(){
 // int[] arr = {3,4,2,1,2,3,7,1,1,1,3};
  //int[] arr = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
  //int[] arr = {2,3,1,1,4};
  int[] arr = {1,1,1,1};
  System.out.println(ArrayProblem.solve14(arr,0,arr.length-1));
 }

 @Test
 void solve14V1(){
  // int[] arr = {3,4,2,1,2,3,7,1,1,1,3};
  //int[] arr = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
  //int[] arr = {2,3,1,1,4};
  int[] arr = {1,1,1,1};
  System.out.println(ArrayProblem.solve14V1(arr));
 }

    @Test
    void loopTest() {
     System.out.println(ArrayProblem.loopTest(0));
 }

  @Test
 void priorityRemoveTest(){
   PriorityQueue<Integer> pq = new PriorityQueue<>();
   pq.add(4);
   pq.add(2);
   pq.add(6);
   pq.add(1);
   System.out.println(pq);
   pq.remove(4);
   System.out.println(pq
   );

  }

    @Test
    void solve16() {
     int[] arr = {-4,5,-6,2,7};
        System.out.println( ArrayProblem.solve16(arr));
    }
}
