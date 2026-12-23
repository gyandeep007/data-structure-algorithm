package com.google.competitive.slidingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VariableSizeWindowProblem {

    // largest subarray of sum k
    public static String solve1(int[] arr,int k){
        int i=0,j=0,sum=0;
        int ans = Integer.MIN_VALUE;
        int startIndex=0;
        int endIndex = 0;
        while (j < arr.length){
            sum += arr[j];
            if(sum < k){
                j++;
                continue;
            }else if(sum == k){
               if(ans < j-i+1) {
                   ans = j-i+1;
                   startIndex = i;
                   endIndex = j;
               }
                j++;
            }else{
                while (sum>k){
                    sum -= arr[i];
                    i++;
                }
                if(sum == k){
                    if(ans < j-i+1) {
                        ans = j-i+1;
                        startIndex = i;
                        endIndex = j;
                    }

                }
                j++;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("sub array with sum "+k+" having start index "+startIndex+" and end index "+endIndex);
        return sb.toString();
    }

    //largest substring with K unique character
    public static String solve2(String input,int k){
        int i=0,j=0,ans=Integer.MIN_VALUE,count=0;
        int startIndex=0;
        int endIndex = 0;
        Map<Character,Integer> map = new HashMap<>();

        while (j < input.length()){
            if(!map.containsKey(input.charAt(j))){
                map.put(input.charAt(j),1);
                count++;
            }else{
                map.put(input.charAt(j),map.get(input.charAt(j))+1);
            }

            if(count < k){
                j++;
                continue;
            }else if(count == k){
                if(ans < j-i+1) {
                    ans = j-i+1;
                    startIndex = i;
                    endIndex = j;
                }
                j++;
            }else {
                while (count > k){
                    int countOf = map.get(input.charAt(i));
                    countOf = countOf-1;
                    if(countOf == 0){
                        count--;
                    }
                    map.put(input.charAt(i),countOf);
                    i++;
                }
                if(count == k){
                    if(ans < j-i+1) {
                        ans = j-i+1;
                        startIndex = i;
                        endIndex = j;
                    }
                }
                j++;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("sub array of length "+(endIndex-startIndex+1)+" with  "+k+" unique character  having start index "+startIndex+" and end index "+endIndex);
        return sb.toString();
    }
    // largest substring with all unique character
    public static int solve3(String input){
        int i=0,j=0,ans = Integer.MIN_VALUE,count=0;
        Map<Character,Integer> map = new HashMap<>();

        while (j < input.length()){
            if(!map.containsKey(input.charAt(j))){
                map.put(input.charAt(j),1);
                count++;
            }else{
                map.put(input.charAt(j),map.get(input.charAt(j))+1);
            }

            if(j-i+1 == count){
                ans = Math.max(ans,j-i+1);
                j++;
            }else if(j-i+1 > count){
                while (j-i+1 > count){
                    int countOf  = map.get(input.charAt(i))-1;
                    if(countOf == 0){
                        count--;
                    }
                    map.put(input.charAt(i),countOf);
                    i++;
                }
                if(j-i+1 == count){
                    ans = Math.max(ans,count);
                }
                j++;
            }
        }
        return ans;
    }
    //count number of subarray with given sum k
    public static int solve4(int[] arr,int k){
        int i=0,j=0;
        int sum=0;
        int count=0;
        while (j<arr.length){
            sum+=arr[j];
            if(sum<k){
                j++;
                continue;
            }else if(sum == k){
                count++;
                j++;
            }else {
                while (sum>k){
                    sum=sum-arr[i];
                    i++;
                }
                if(sum==k)
                    count++;
                j++;
            }
        }
        return count;
    }
    //minimum window substring
    public static String solve4V1(String s, String t) {
        String ans = "";
        int minLength = Integer.MAX_VALUE;
        Map<Character, Integer> map = new HashMap<>();
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int size = map.size();

        int i = 0, j = 0;
        while (j < s.length()) {
            char current = s.charAt(j);
            if (map.containsKey(current)) {
                int currentCount = map.get(current);
                currentCount--;
                if (currentCount == 0) size--;
                map.put(current, currentCount);
            }
            if (size > 0) {
                j++;
                continue;
            }
            else if (size == 0) {
                if (j-i+1<minLength) {
                    minLength = j-i+1;
                    ans = s.substring(i, j + 1);
                }
                while (size == 0) {
                    char curr = s.charAt(i);
                    if (map.containsKey(curr)) {
                        int currCount = map.get(curr);
                        currCount++;

                        if (currCount > 0) size++;
                        map.put(curr, currCount);

                    }
                    i++;
                    if (size == 0) {
                        if (j-i+1<minLength) {
                            minLength = j-i+1;
                            ans = s.substring(i, j + 1);
                        }
                    }


                }

                j++;
            }
        }
        return ans;
    }

    public static int solve4V2(String input){
        Map<Character,Integer> map = new HashMap<>();
        int i=0;int j=0;
        int length = Integer.MIN_VALUE;
        while (j<input.length()){
            if(map.containsKey(input.charAt(j))){
                int next_i = map.get(input.charAt(j))+1;
                for (;i<next_i;i++){
                    map.remove(input.charAt(i));
                }
            }
            length=Math.max(length,j-i+1);
            map.put(input.charAt(j),j);
            j++;
        }
        return length;
    }

    //find largest subarray with atmost k 0's
    public static int solve5(int[] arr,int k){
        int i=0,j=0,ans=0;
        int count=0;
        while (j<arr.length){
            if(arr[j] == 0)
                count++;
            if(count<=k){
                ans=Math.max(ans,j-i+1);
                j++;

                continue;
            }else {
                while (count>k){
                    if(arr[i] == 0)
                        count--;
                    i++;
                }
                j++;
            }
        }
        return ans;
    }

   public static List<String> generateAllSubarrays(int[] arr){
        List<String> output = new ArrayList<>();
       for (int i = 0; i <arr.length ; i++) {
           StringBuilder sb = new StringBuilder();
           for (int j = i; j <arr.length ; j++) {

                   sb.append(arr[j]);

               output.add(sb.toString());
           }
       }
       return output;
   }
}
