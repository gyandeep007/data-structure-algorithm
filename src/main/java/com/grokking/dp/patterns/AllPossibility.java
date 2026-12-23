package com.grokking.dp.patterns;

import java.util.*;

public class AllPossibility {
    //stickers to spell word

    public static int minStickers(String[] stickers,String target){
        Map<String,Integer> cache = new HashMap<>();
        cache.put("",0);
        int ans = solve2(stickers,target,cache);
        return ans==Integer.MAX_VALUE?-1:ans;
    }

    public static int solve1(String[] stickers,String target){
        if(target.length()==0){
            return 0;
        }
        int ans = Integer.MAX_VALUE;
        for (String sticker:stickers){
            String newTarget = subtract(sticker,target);
            if(newTarget.length()<target.length()){
                int temp = solve1(stickers,newTarget);
                if(temp != Integer.MAX_VALUE){
                    ans = Math.min(ans,1+temp);
                }
            }
        }
        return ans;
    }

    private static String subtract(String sticker, String target) {
        int[] targetCount = new int[26];
        for (char c:target.toCharArray()){
            targetCount[c-'a']++;
        }

        for (char c:sticker.toCharArray()){

            if(targetCount[c-'a']>0) {
                targetCount[c - 'a']--;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<26;i++){
            while(targetCount[i]>0){
                char c = (char) ('a'+i);
                sb.append(c);
                targetCount[i]--;
            }
        }
        return sb.toString();
    }

    public static int solve2(String[] stickers, String target, Map<String,Integer> cache){
        if(cache.containsKey(target)){
            return cache.get(target);
        }
        if(target.length()==0){
            return 0;
        }
        int ans = Integer.MAX_VALUE;
        for(String sticker:stickers){
//            if(sticker.charAt(0) != target.charAt(0)){
//                continue;
//            }
            String subTarget = subtract2(sticker,target);
            if(subTarget.length()<target.length()){
                int temp = solve2(stickers,subTarget,cache);
                ans = Math.min(ans,1+temp);
            }
        }
        cache.put(target,ans);
        return ans;
    }

    public static String subtract2(String sticker,String target){
        int[] stickerCount = new int[26];
        for(char c:target.toCharArray()){
            stickerCount[c-'a']++;
        }

        for(char c:sticker.toCharArray()){
            stickerCount[c-'a']--;
        }
        StringBuilder sb = new StringBuilder();
        for(char c:target.toCharArray()){
            while(stickerCount[c-'a']>0){
                sb.append(c);
                stickerCount[c-'a']--;
            }
        }
        return sb.toString();

    }

    //k partition
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum=0;
        for(int num:nums){
            sum+=num;
        }
        if(sum%k!=0){
            return false;
        }
        int[] dp = new int[k];
        Arrays.sort(nums);

// Reverse in-place
        for (int i = 0; i < nums.length / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - 1 - i];
            nums[nums.length - 1 - i] = temp;
        }

        return solve(0,nums,dp,sum/k);
    }

    public boolean solve(int index,int[] nums,int[] dp,int target){
        if(index == nums.length){
            return true;
        }

        for(int i=0;i<dp.length;i++){
            if(dp[i]+nums[index]<=target){
                dp[i]+=nums[index];
                boolean canPartition=solve(index+1,nums,dp,target);
                if(canPartition){
                    return true;
                }
                dp[i]-=nums[index];
            }
        }
        return false;
    }
}
