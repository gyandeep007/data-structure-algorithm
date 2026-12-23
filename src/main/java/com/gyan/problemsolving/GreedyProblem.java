package com.gyan.problemsolving;


import java.util.*;

public class GreedyProblem {

    //given an array of coins and target value
    //how will you pay in minimum coins
    //this is greedy solution which is not applicable to all cases
    public static int solve1(int[] coins,int sum){
        Arrays.sort(coins);
        int count=0;
        int i=coins.length-1;
        while (sum> 0 && i>=0){
            if(sum >= coins[i]){
                int k = sum/coins[i];
                count +=k;
                sum -=k*coins[i];
            }else{
                i--;
            }
        }
        return count;
    }

     //Activity Select Problem
    public static int solve2(int[] start,int[] end,int n){
        Pair[] activities = new Pair[n];
        for (int i = 0; i <n ; i++) {
            activities[i] = new Pair(start[i],end[i]);
        }
        Arrays.sort(activities, Comparator.comparingInt(a -> a.end));
        int ans =1;
        Pair prev = activities[0];
        for (int i = 1; i <n ; i++) {
            if(prev.end <activities[i].start){
                ans=ans+1;
                prev = activities[i];
            }
        }
        return ans;
    }

    //minimum platform required
    public static int solve3(int[] arrivals,int[] departure,int n){
        List<Pair> events = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            events.add(new Pair(arrivals[i],0));
            events.add(new Pair(departure[i],1));
        }
        Collections.sort(events, Comparator.comparingInt(e -> e.start));
        int minPlatform=0;
        int freePlatform = 0;
        for (Pair pair:events
             ) {
           if(pair.end == 1){
               freePlatform++;
           } else{
               if(freePlatform == 0)
                   minPlatform++;
               else
                   freePlatform--;
           }
        }
        return  minPlatform;
    }

    //kill the monster
    public static int solve4(int[] arr,int n,int hp,int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for (int i = 0; i <n ; i++) {
            if(arr[i] < 0){
                hp +=-arr[i];
                continue;
            }
            hp = hp-arr[i];
            pq.add(arr[i]);
            while (hp<=0 && k>0 && !pq.isEmpty()){
                hp += pq.poll();
                k--;
            }
            if(hp <0)
                return i;
            if(hp == 0)
                return i+1;
        }
        return arr.length;
    }

    public static int solve5(int[] wt,int n,int W,int B){
        Arrays.sort(wt);
        Comparator<Pair> comparator = (p1,p2)-> {return p1.start < p2.start?1:-1;}
        ;
        PriorityQueue<Pair> pq = new PriorityQueue<>(comparator);
        boolean[] visited = new boolean[n];
        int i=0;
        int ans=0;
        for (int j = n-1; j >=0 ; j--) {
            while (i<j && wt[i]+wt[j] <= W){
                pq.add(new Pair(wt[i],i));
                i++;
            }
            if(visited[j])
                continue;
            if(!pq.isEmpty() && j == pq.peek().end) {
                pq.poll();
            }

            while (!pq.isEmpty() && wt[j] - pq.peek().start <= B){
                if(visited[pq.peek().end]){
                    pq.poll();
                    continue;
                }
                visited[j] = visited[pq.peek().end] = true;
                pq.poll();
                break;
            }
            ans++;
        }
        return ans;
    }

    //maximum number of guests
    public static int solve6(int[] arrival,int[] departure,int n){
        List<Pair> events = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            events.add(new Pair(arrival[i],0));
            events.add(new Pair(departure[i],1));
        }
        Collections.sort(events,Comparator.comparingInt(e->e.start));
        int ans=0;
        int max = Integer.MIN_VALUE;
        for (Pair event:events
             ) {
            if(event.end == 1){
                ans=ans-1;
            }else
                ans=ans+1;
           max = Math.max(max,ans);

        }
        return max;
    }
    static class Pair{
        int start;
        int end;

        public Pair(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public static int maxBatches(int[] products) {
        Arrays.sort(products); // Step 1: Sort the product counts
        int batchCount = 0;  // Number of batches formed
        int prevBatchSize = 0;  // Previous batch size

        int i = 0;  // Pointer to traverse the sorted products
        int n = products.length;

        while (i < n) {
            Set<Integer> uniqueTypes = new HashSet<>();
            int batchSize = 0;

            // Form a batch ensuring distinct products
            while (i < n && batchSize <= prevBatchSize) {
                if (!uniqueTypes.contains(products[i])) {
                    uniqueTypes.add(products[i]);
                    batchSize++;
                }
                i++;  // Move to the next product
            }

            // If we successfully formed a batch, update and continue
            if (batchSize > prevBatchSize) {
                batchCount++;
                prevBatchSize = batchSize;
            } else {
                break;  // No further valid batches can be formed
            }
        }

        return batchCount;
    }
}
