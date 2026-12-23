package com.neetcode;

import java.util.*;

public class NumberInPi {
    static int[] count = new int[1];

    public static int solve(String input, List<Integer> numbers){
        Set<Integer> listAsSet = new HashSet<>();
        for (int num:numbers){
            listAsSet.add(num);
        }
        return solve1(input,0,input.length()-1,listAsSet);
    }


    public static int numbersInPi(String input, List<String> numbers){
        Set<String> listAsSet = new HashSet<>();
        for (String num:numbers){
            listAsSet.add(num);
        }
        return solve3(input,0,input.length()-1,listAsSet);
    }



    public static int solve(String input,Set<Integer> numbers){
        if(input.length()==0){
            return Integer.MAX_VALUE;
        }

        if(numbers.contains(Integer.valueOf(input))){
            return 0;
        }


        int ans = Integer.MAX_VALUE;
        for (int i=1;i<input.length();i++){
             if(numbers.contains(Integer.valueOf(input.substring(0,i)))){
                 int subProblem = solve(input.substring(i),numbers);
                 if(subProblem !=Integer.MAX_VALUE){
                     ans = Math.min(ans,1+subProblem);

                 }
            }

        }
        return ans;
    }

    public static int solve1(String input,int start,int end,Set<Integer> numbers){
        if(start>end){
            return Integer.MAX_VALUE;
        }

        if(start == end && !numbers.contains(Integer.valueOf(input.substring(start,end+1)))){
            return Integer.MAX_VALUE;
        }
        if(numbers.contains(Integer.valueOf(input.substring(start,end+1)))){
            return 0;
        }

        int ans=Integer.MAX_VALUE;
        for (int i=start;i<end;i++){
            if(numbers.contains(Integer.valueOf(input.substring(start,i+1)))){
                int subProblem = solve1(input,i+1,end,numbers);
                if(subProblem != Integer.MAX_VALUE){
                    ans = Math.min(ans,1+subProblem);
                }
            }
        }
        return ans;
    }

    public static int solve2(String input,int start,int end,Set<Integer> numbers){
//        if(start>end){
//            return Integer.MAX_VALUE;
//        }

        if(start == end){
            return isExist(input,start,end,numbers)?0:Integer.MAX_VALUE;
        }

        if(isExist(input,start,end,numbers)){
            return 0;
        }
        int ans = Integer.MAX_VALUE;
        for (int i=start;i<end;i++){

            if(isExist(input,start,i,numbers)){
                int subProblem = solve2(input,i+1,end,numbers);
                if(subProblem != Integer.MAX_VALUE){
                    ans=Math.min(ans,1+subProblem);
                }
            }
        }
        return ans;
    }

    public static boolean isExist(String input,int start,int end,Set<Integer> lists){
        return lists.contains(Integer.valueOf(input.substring(start,end+1)));
    }

    public static int solve3(String input,int start,int end,Set<String> numbers){
//        if(start>end){
//            return Integer.MAX_VALUE;
//        }
         count[0]++;
        if(start == end){
            return numbers.contains(input.substring(start,end+1))?0:Integer.MAX_VALUE;
        }

        if(numbers.contains(input.substring(start,end+1))){
            return 0;
        }
        int ans = Integer.MAX_VALUE;
        for (int i=start;i<end;i++){

            if(numbers.contains(input.substring(start,i+1))){
                int subProblem = solve3(input,i+1,end,numbers);
                if(subProblem != Integer.MAX_VALUE){
                    ans=Math.min(ans,1+subProblem);
                }
            }
        }
        return ans;
    }

    public static int solve3Dp(String input,int start,int end,Set<String> numbers,int[][] dp){
//        if(start>end){
//            return Integer.MAX_VALUE;
//        }
        if(dp[start][end] !=-1){
            return dp[start][end];
        }
        count[0]++;
        if(start == end){
            return numbers.contains(input.substring(start,end+1))?0:Integer.MAX_VALUE;
        }

        if(numbers.contains(input.substring(start,end+1))){
            return 0;
        }
        int ans = Integer.MAX_VALUE;
        for (int i=start;i<end;i++){

            if(numbers.contains(input.substring(start,i+1))){
                int subProblem = solve3Dp(input,i+1,end,numbers,dp);
                if(subProblem != Integer.MAX_VALUE){
                    ans=Math.min(ans,1+subProblem);
                }
            }
        }
        return dp[start][end]=ans;
    }


    //final and clean code
    public static<T> int numbersInPiV1(String input, Set<T> number, int idx, Map<Integer,Integer> cache){
        if(idx == input.length()){
            return -1;
        }

        if(cache.containsKey(idx)){
            return cache.get(idx);
        }

        int ans = Integer.MAX_VALUE;
        for (int i=idx;i<input.length();i++){
            String prefix = input.substring(idx,i+1);
            if(number.contains(prefix)){
                int minSpacesInSuffix = numbersInPiV1(input,number,i+1,cache);
                ans=Math.min(ans,1+minSpacesInSuffix);
            }
        }
        cache.put(idx,ans);
        return ans;
    }
}
