package com.gyan.datastructure.heap;





import org.apache.commons.lang3.tuple.Pair;

import java.util.*;

public class Problem {

    //sort k-sorted array
    public static void solve1(int[] arr,int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i <=k ; i++) {
            pq.add(arr[i]);
        }

        int index=0;
        for (int i = k+1; i < arr.length ; i++) {
           arr[index++] = pq.poll();
           pq.add(arr[i]);
        }
        while (!pq.isEmpty()){
            arr[index++] = pq.poll();
        }
    }

    //k largest element in array
    public static void solve2(int[] arr,int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>(k);
        for (int i = 0; i <arr.length ; i++) {
            if(i<k) {
                pq.add(arr[i]);
            }else if(arr[i] > pq.peek()){
                pq.poll();
                pq.add(arr[i]);
            }
        }
        System.out.println(pq);

    }

    //print k closet in array
    public static void solve3(int[] arr,int k,int x){
        boolean[] visited = new boolean[arr.length];
        for (int i = 0; i <k ; i++) {
            int min_diff = Integer.MAX_VALUE;
            int min_diff_index = -1;
            for (int j = 0; j <arr.length ; j++) {
                if(!visited[j] &&Math.abs(arr[j]-x)<=min_diff){
                    min_diff = Math.abs(arr[j]-x);
                    min_diff_index = j;
                }
            }
            System.out.println(arr[min_diff_index]);
            visited[min_diff_index]=true;
        }
    }
    //closet element using priority queue
    public static void solve4(int[] arr,int k,int x){
        PriorityQueue<Pair<Integer,Integer>> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i <k ; i++) {
            pq.add( Pair.of(Math.abs(arr[i]-x),i));
        }

        for (int i = k; i <arr.length ; i++) {
            int diff = Math.abs(arr[i]-x);
            if(diff<pq.peek().getKey()){
                pq.poll();
                pq.add(Pair.of(diff,i));
            }
        }
        while (!pq.isEmpty()) {
            System.out.println(arr[pq.poll().getValue()]);
        }
    }

    //connect n ropes with minimum cost
    public static int solve5(int[] arr,int n){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i <n ; i++) {
            pq.add(arr[i]);
        }
        int sum = 0;
        while (pq.size()>1){
            int i = pq.poll();
            int j = pq.poll();
            int result = i+j;
            sum +=result;
            pq.add(result);
        }
        return sum;
    }
    //maximum number of events
    public static int solve6(int[][] events){
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt((int[] event)->event[0]).
                                             thenComparing((int[] event)->event[1]));
        for (int[] event:events){
            pq.add(event);
        }
        int last_attended_event=-1;
        int attended=0;
        while (!pq.isEmpty()){
            int[] event = pq.poll();
            if(last_attended_event<event[0]){
                last_attended_event=event[0];
                attended++;
            }else if(last_attended_event+1<=event[1]){
                event[0]=last_attended_event+1;
                pq.add(event);
            }
        }
        return attended;
    }
    //merge k sorted array
    public static List<Integer> solve7(int[][] arr){
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        for (int i=0;i<arr.length;i++){
            queue.add(new int[]{arr[i][0],i,0});
        }
        List<Integer> sortedList = new ArrayList<>();
        while (!queue.isEmpty()){
            int[] current  = queue.poll();
            int value = current[0];
            int row = current[1];
            int col = current[2];
            sortedList.add(value);
            if(col+1<arr[row].length){
                queue.add(new int[]{arr[row][col+1],row,col+1});
            }
        }
        return sortedList;
    }
    public static List<Integer> solve7V1(int[][] arr){
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        for (int i=0;i<arr.length;i++){
            queue.add(new int[]{arr[i][0],i,0});
        }
        List<Integer> sortedList = new ArrayList<>();
        while (!queue.isEmpty()){
            int[] current  = queue.poll();
            int value = current[0];
            int row = current[1];
            int col = current[2];
            sortedList.add(value);
            if(col+1<arr[row].length){
                queue.add(new int[]{arr[row][col+1],row,col+1});
            }
        }
        return sortedList;
    }

    public static int kthSmallest(int[] arr, int k) {
        // Your code here
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for(int num:arr){
            if(pq.isEmpty() || pq.size()<k){
                pq.add(num);
            }else if(pq.peek()>num){
                pq.poll();
                pq.add(num);
            }

        }
        return pq.peek();
    }


    public static void priorityTest(){
        Student s1 = new Student(1,"d");
        Student s2 = new Student(1,"e");
        Student s3 = new Student(1,"f");
        Student s4 = new Student(2,"a");
        Student s5 = new Student(2,"b");
        Student s6 = new Student(2,"c");
        PriorityQueue<Student> queue = new PriorityQueue<>(Comparator.comparing(Student::getName)
                                                                         .thenComparing(Student::getId));
        queue.add(s1);
        queue.add(s2);
        queue.add(s3);
        queue.add(s4);
        queue.add(s5);
        queue.add(s6);

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());

        }
    }


    public static class Student{
        int id;
        String name;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    '}';
        }
    }

    public static void testPriorityQueueWithMultipleValue(List<ValueStore> valueStores){
        PriorityQueue<ValueStore> priorityQueue = new PriorityQueue<>(
                Comparator.comparingInt((ValueStore valueStore)-> valueStore.val1)
                        .thenComparing(valueStore -> valueStore.val2).reversed()
        );
        priorityQueue.addAll(valueStores);
        while (!priorityQueue.isEmpty()){
            System.out.println(priorityQueue.poll());
        }
    }

}
