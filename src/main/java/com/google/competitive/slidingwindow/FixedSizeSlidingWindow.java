package com.google.competitive.slidingwindow;

import java.util.*;

public class FixedSizeSlidingWindow {


    //first negative number in every window of size k
    public static String solve1(int[] arr,int n,int k){
        int i=0,j=0;
        StringBuilder sb = new StringBuilder();
        Queue<Integer> queue = new ArrayDeque<>();

        while (j < n ){
            if(arr[j] < 0){
                queue.add(arr[j]);
            }

            if(j-i+1 < k){
                j++;
                continue;
            }else if(j-i+1 == k){

                if(queue.isEmpty()){
                    sb.append(0);
                }else{
                    sb.append(queue.peek());
                    if(arr[i] == queue.peek()){
                        queue.poll();
                    }
                }
                i++;
                j++;
                if(j!=n){
                    sb.append(",");
                }
            }
        }

        return sb.toString();
    }

    //count occurrence of Anagrams
    public static Map<Character,Integer> elementMap(String pattern){
        Map<Character,Integer> map = new HashMap<>();
        for (int i = 0; i <pattern.length() ; i++) {
            if(!map.containsKey(pattern.charAt(i))){
                map.put(pattern.charAt(i),1);
            }else{
                map.put(pattern.charAt(i),map.get(pattern.charAt(i))+1);
            }
        }
        return map;
    }

    public static int solve2(String input,String ptr){
        int i = 0, j = 0;
        int n = input.length();
        int maxCount = 0;
        Map<Character, Integer> table = new HashMap<>();
        for (int k = 0; k < ptr.length(); k++) {
            char item = ptr.charAt(k);
            if (!table.containsKey(item))
                table.put(item, 1);
            else {
                table.put(item, table.get(item) + 1);
            }
        }
        int count = table.size();
        int k = ptr.length();
        while (j < n) {
            if (table.containsKey(input.charAt(j))) {
                int updatedCount = table.get(input.charAt(j));
                updatedCount = updatedCount - 1;
                if (updatedCount == 0)
                    count--;

                table.put(input.charAt(j), updatedCount);
            }

            if (j - i + 1 < k) {
                j++;
                continue;
            } else if (j - i + 1 == k) {
                if (count == 0)
                    maxCount++;

                if (table.containsKey(input.charAt(i))) {
                    int updatedCount = table.get(input.charAt(i));
                    if (updatedCount == 0)
                        count++;
                    table.put(input.charAt(i), updatedCount + 1);
                }
                i++;
                j++;
            }
        }
        return maxCount;
    }
    // program to find maximum of all subarray of size k bruteforce
    public static List<Integer> solve3V3(int[] arr,int k){
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i <arr.length-k+1 ; i++) {
            int maxSum = Integer.MIN_VALUE;
            for (int j = i; j <i+k ; j++) {
                maxSum=Math.max(maxSum,arr[j]);
            }
            list.add(maxSum);
        }
        return list;
    }

    // program to find maximum of all subarray of size k
    public static String solve3V1(int[] arr,int k){
        int i=0,j=0;
        StringBuilder ans = new StringBuilder();
        Queue<Integer> queue = new ArrayDeque<>();

        while (j<arr.length){

            while (!queue.isEmpty() && queue.peek() < arr[j] ){
                queue.poll();
            }
            queue.add(arr[j]);

            if(j-i+1 <k){
                j++;
                continue;
            }else if(j-i+1 == k){
                ans.append(queue.peek());

                if(arr[i] == queue.peek()){
                    queue.poll();
                }

                i++;
                j++;
                if(j != arr.length){
                    ans.append(",");
                }
            }
        }
        return ans.toString();
    }

    public static int solve3V2(int[] arr,int n,int k){
        int i=0;
        int j=0;
        int sum=0;
        int maxSoFar = Integer.MIN_VALUE;

        while (j<n){
            sum+=arr[j];
            if(j-i+1<k){
                j++;
            }else if(j-i+1 == k){
                maxSoFar = Math.max(sum,maxSoFar);
                sum = sum-arr[i];
                i++;
                j++;
            }
        }
        return maxSoFar;
    }

    //First negative integer in every window of size k
    public static List<Integer> solve4(int[] arr,int n,int k){
        int i=0;
        int j=0;
        List<Integer> list = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        while (j<n){
            if(arr[j]<0){
                queue.add(arr[j]);
            }
            if(j-i+1<k){
                j++;
            }else if(j-i+1 == k){
                int number = queue.isEmpty()?0: queue.peek();
                list.add(number);
                if(!queue.isEmpty()  && arr[i] == queue.peek())
                    queue.poll();
                i++;
                j++;
            }
        }
        return list;
    }

    public static int solve5(String input,String pat){
        Map<Character,Integer> map = new HashMap<>();
        int i=0;
        int j=0;
        int ans=0;

        int n = input.length();
        int k = pat.length();
        for (char c:pat.toCharArray()) {
            if(map.containsKey(c)){
                map.put(c,map.get(c)+1);
            }else{
                map.put(c,1);

            }

        }
        int count=map.size();

        while (j<n){
            char current = input.charAt(j);
            if(map.containsKey(current)){
                int temp = map.get(current);
                temp=temp-1;
                map.put(current,temp);
                if(temp ==0) {
                    count--;
                }
            }
            if(j-i+1<k){
                j++;
            }else if(j-i+1 == k){
                if(count==0)
                    ans++;
                if(map.containsKey(input.charAt(i))){
                    int temp=map.get(input.charAt(i));
                    if (temp==0)
                       count++;
                    map.put(input.charAt(i),temp+1);
                }
                i++;
                j++;
            }
        }
        return ans;
    }

  //Maximum of all subarrays of size K
    public static List<Integer> solve6(int[] arr,int n,int k){
        List<Integer> list = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        int i=0;
        int j=0;
        while (j<n){
            if(queue.isEmpty()){
                queue.add(arr[j]);
            }else{
                while (!queue.isEmpty() && arr[j] > queue.peek()){
                    queue.poll();
                }
                queue.add(arr[j]);
            }
            if(j-i+1<k){
                j++;
            }else if(j-i+1 == k){
                list.add(queue.peek());
                if(arr[i] == queue.peek())
                    queue.poll();
                i++;
                j++;
            }
        }
        return list;
    }

    //contains duplicate
    public static boolean solve2(int[] arr,int k){
        int i=0;
        int j=0;
        Set<Integer> set = new HashSet<>();
        while (j<arr.length){
            if(set.contains(arr[j])){
                return true;
            }
            set.add(arr[j]);
            if(j-i<k){
                j++;
                continue;
            }else if(j-i==k){
                set.add(arr[j]);
                set.remove(arr[i]);
                i++;
                j++;

            }
        }
        return false;
    }

    public static boolean solve2V1(int[] nums,int k){
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i]))
                return true;
            set.add(nums[i]);
            if(set.size()>k){
                set.remove(nums[i-k]);
            }
        }

        return false;
    }
}
