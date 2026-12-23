package com.grokking.dp;

import java.util.*;

public class Problem {
    static Map<String,Integer> map;

    public static int decodeWays(String s,int n){
        if(n<=0){
            return 0;
        }
        if(n==1 && isValid(s)){
            return 1;
        }
        int count=0;

        if(n>2) {
            String twoLength = s.substring(n - 2, n);
            if(isValid(twoLength)){
                count+=1;
            }
        }
        if(n>1) {
            String oneLength = s.substring(n - 1, n);
            if(isValid(oneLength)){
                count+=1;
            }
        }


        return count+decodeWays(s.substring(0,n-1),n-1);
    }

    public static boolean isValid(String s){
        if(s.charAt(0) == '0'){
            return  false;
        }

        int num = Integer.parseInt(s);
        return num>=1 && num<=26;
    }


    public static int minimumFinishTime(int[][] tires, int changeTime, int numLaps) {
        int n=tires.length;
        int max = Integer.MAX_VALUE/2;

        int[][] dp = new int[n+1][numLaps+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<numLaps+1;j++){
                if(i==0){
                    dp[i][j]=max;
                }
                if(j==0){
                    dp[i][j]=0;
                }
            }
        }

        for(int i=1;i<n+1;i++){
            dp[i][1] = Math.min(dp[i-1][1],tires[i-1][0]);
        }
        boolean useTire=true;
            for (int j=2;j<numLaps+1;j++){
                int changeTire = dp[1][j-1]+changeTime+tires[0][0];
                int sameTire = tires[0][0]*(int)Math.pow(tires[0][1],j-1);
                if(sameTire<changeTire){
                    dp[1][j] = sameTire;
                }
             dp[1][j] = Math.min(dp[1][j-1]+changeTime+tires[0][0],tires[0][0]*(int)Math.pow(tires[0][1],j-1));
            }

        for(int i=2;i<n+1;i++){
            for(int j=2;j<numLaps+1;j++){
                int firstChoice = dp[i-1][j];
                int secondChoice = dp[i-1][j-1]==max?max:dp[i-1][j-1]+changeTime+tires[i-1][0];
                int thirdChoice = tires[i-1][0]*(int)Math.pow(tires[i-1][1],j-1);
                int fourthChoice = j-1>0?tires[i-1][0]*(int)Math.pow(tires[i-1][1],j-2)+changeTime+tires[i-1][0]:max;

                dp[i][j] = Math.min(firstChoice,Math.min(secondChoice,Math.min(thirdChoice,fourthChoice)));
            }
        }

        return dp[n][numLaps]+1;
    }


    public static boolean isMatch(String s, String p) {
        return solve(s,s.length(),p,p.length());
    }

    public static boolean solve(String s,int n,String p,int m){
        if(n==0 && m==0){
            return true;
        }
        if(n>0 && m==0){
            return false;
        }
        if(n==0 && m>0){
            if(allStar(p,m)){
                return true;
            }else{
                return false;
            }
        }
        if(p.charAt(m-1) == '.' || s.charAt(n-1) == p.charAt(m-1)){
            return solve(s,n-1,p,m-1);
        }
        if(p.charAt(m-1) == '*'){
            return solve(s,n,p,m-1)||solve(s,n-1,p,m);
        }

        return false;

    }

    public static boolean allStar(String s,int n){
        StringBuilder sb = new StringBuilder();
        sb.deleteCharAt(sb.length()-1);
        while(n>0){
            if(s.charAt(n-1) != '*'){
                return false;
            }
            n--;
        }
        return true;
    }

    //jump game
    public static int solve21(int[] nums,int index,int target,int[] dp){
        if(index == target){
            return 0;
        }
        if(dp[index] != -1){
            return dp[index];
        }
        int jumpRequired = Integer.MAX_VALUE;
        for(int i=1;i<=nums[index];i++){
            jumpRequired = Math.min(jumpRequired,solve21(nums,index+i,target,dp));
        }
        return dp[index] =jumpRequired != Integer.MAX_VALUE?jumpRequired+1:Integer.MAX_VALUE;
    }

    public static boolean canJump(int[] nums) {
        int lastIndex = nums.length-1;
        for(int i=lastIndex-1;i>=0;i++){
            if(i+nums[i]>=lastIndex){
                lastIndex=i;
            }}
        return lastIndex==0;

    }

    public static boolean isScramble(String s1, String s2) {
        if(s1.length() != s2.length()){
            return false;
        }
        if(s1.equals(s2)){
            return true;
        }
        for(int l=1;l<s1.length();l++){
            String firstLeft = s1.substring(0,l);
            String firstRight = s1.substring(l);
            String secondLeft = s2.substring(0,l);
            String secondRight = s2.substring(l);

            if(isScramble(firstLeft,secondLeft) && isScramble(firstRight,secondRight)){
                return true;
            }
            if(isScramble(firstLeft,s2.substring(s2.length()-l)) && isScramble(secondLeft,s1.substring(0,l))){
                return true;
            }
        }
        return false;
    }

    public static int countNumbers(String l, String r, int b) {
        int count=0;
        int lAsInt = Integer.parseInt(l);
        int rAsInt = Integer.parseInt(r);
        for(int i=lAsInt;i<=rAsInt;i++){
            //int temp = i;
            int num = i/b;
            int rem = i%b;
            if(num<=rem){
                count++;
            }
        }
        return count;
    }

    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> output = new ArrayList<>();
        output.add(Arrays.asList(1));
        for(int i=1;i<numRows;i++){
            List<Integer> result = new ArrayList<>(output.get(i-1));
            result.add(1);
            int k=0;
            int start = 1;
            int end = i-1;
            while(start<=end){
                result.set(start,output.get(i-1).get(k)+output.get(i-1).get(k+1));
                start++;
                k++;
            }
            output.add(result);
        }
        return output;
    }

    public static int rob(int[] nums) {
        int k = nums.length-nums.length/2;
        return solve(nums,nums.length,k);
    }

    public static int solve(int[] nums,int n,int k){
        if(k==0){
            return 0;
        }
        if(n==0){
            n=nums.length;
        }


        return Math.max(nums[n-1]+solve(nums,(2*n-2)%n,k-1),solve(nums,(2*n-1)%n,k));
    }

    public static int burst(List<Integer> balloons){
        if(balloons.size() ==3){
            return balloons.get(1);
        }
        int ans = Integer.MIN_VALUE;
        for (int i=1;i< balloons.size()-1;i++){
            int temp = balloons.get(i-1)*balloons.get(i)*balloons.get(i+1);
            int val = balloons.get(i);
            balloons.remove(i);
            temp+=burst(balloons);
            ans = Math.max(ans,temp);
            balloons.add(i,val);
        }
        return ans;
    }




    public static int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] == b[0]) {
                return b[1] - a[1]; // height descending for same width
            } else {
                return a[0] - b[0]; // width ascending
            }
        });

        int[] result = new int[envelopes.length];
        int k=0;
        result[k++] = envelopes[0][1];

        for(int i=1;i<envelopes.length;i++){
            if(envelopes[i][1]>result[k-1]){
                result[k++] = envelopes[i][1];
            }else{
                int index = findIndex(result,0,i-1, envelopes[i][1]);
                result[index] = envelopes[i][1];
            }
        }
        return k;


    }

    public static int findIndex(int[] arr,int start,int end,int key){
        if(start==end){
            return start;
        }
        int index=-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]<=key){
                index= mid;
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return index;
    }

    public static int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target+1];
        Arrays.fill(dp,-1);
        solve(nums,target,dp);
        return dp[target];
    }
    public static int solve(int[] nums,int target,int[] dp){
        if(target==0){
            return 1;
        }
        if(dp[target] != -1){
            return dp[target];
        }
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=target){
                ans+=combinationSum4(nums,target-nums[i]);
            }
        }
        return dp[target] =  ans;
    }

    public static int combinationSum4V1(int[] nums,int target){
        int[] dp = new int[target+1];
        dp[0] =1;
        for(int i=1;i<target+1;i++){
            for(int j=0;j<nums.length;j++){
                if(nums[j]<=i){
                    int prev=dp[i-nums[j]];
                    dp[i] = dp[i]+prev;
                }
            }
        }
        return dp[target];
    }

    public static int maxRotateFunction(int[] nums) {
        int maxSum = 0;

        for(int i=0;i<nums.length;i++){
            int j=i;
            int currentSum=0;
            int count = 0;
            while(count<nums.length){
                currentSum+=j*nums[j];
                j=(j+1)%nums.length;
                count++;
            }
            maxSum = Math.max(maxSum,currentSum);
        }
        return maxSum;
    }

    public static int integerReplacement(int n) {


        Map<Long,Integer> cache = new HashMap<>();
        cache.put(1L,0);
        solve(n,cache);
        return cache.get(n);
    }

    public static int solve(long n,Map<Long,Integer> cache){
        if(n==1){
            return 0;
        }
        if(cache.containsKey(n)){
            return cache.get(n);
        }

        if(n%2==0){
            int temp = 1+solve(n/2,cache);
            cache.put(n,temp);
            return cache.get(n);
        }else{
            int temp = 1+Math.min(solve(n-1,cache),solve(n+1,cache));
            cache.put(n,temp);
            return cache.get(n);
        }
    }

    public static List<String> checkRecord(int n) {
        List<String> output = new ArrayList<>();
        map = new HashMap<>();
         checkRecord(n,0,0,0, "", output);
         return  output;
    }

    public static int checkRecord(int n,int present,int absent,int late,String path,List<String> output){
        if(present+absent+late == n){
            output.add(path);
            return 1;
        }
//        String key = present+"->"+"->"+absent+"-->"+late;
//        if(map.get(key) != null){
//            return map.get(key);
//        }


        int ans=0;
        ans+=checkRecord(n,present+1,absent,late,path+'P',output);
        if(absent<1){
            ans+=checkRecord(n,present,absent+1,late,path+'A',output);
        }

        if(late<3){
            ans+=checkRecord(n,present,absent,late+1,path+'L',output);
        }

        return ans;
    }

    public static long scoringOptions (int n) {

        long[] dp = new long[n+1];
        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 3;
        for(int i=4;i<=n;i++){
            dp[i] = dp[i-1]+dp[i-2]+dp[i-4];
        }
        return dp[n];
    }

    public static int findUniquePath(int[][] matrix) {
        // write your code here
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] dp = new int[rows][cols];
        dp[0][0] = 1;
        for(int i=1;i<cols;i++){
            if(dp[0][i] !=1){
                dp[0][i] = dp[0][i-1];
            }
        }
        for(int i=1;i<rows;i++){
            if(dp[i][0] !=1){
                dp[i][0] = dp[i-1][0];
            }
        }
        for(int i=1;i<rows;i++){
            for(int j=1;j<cols;j++){
                if(dp[i][j] !=1){
                    dp[i][j] = dp[i][j-1]+dp[i-1][j];
                }
            }
        }
        // your code will replace the placeholder return statement below
        return dp[rows-1][cols-1];
    }

}
