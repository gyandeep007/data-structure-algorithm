package com.grokking.slidingwindow;

import java.lang.reflect.Array;
import java.util.*;

public class Problem {
    //Repeated DNA Sequences
    public static List<String> findRepeatedDnaSequences(String s) {
        if (s.length() <= 0) return new ArrayList<>();
        List<String> output = new ArrayList<>();
        Map<Character, Integer> table = new HashMap<>();
        table.put('A', 0);
        table.put('C', 1);
        table.put('G', 2);
        table.put('T', 3);
        List<Integer> asInt = new ArrayList<>();
        for (char c : s.toCharArray()) {
            asInt.add(table.get(c));
        }
        int hash = 0;
        int k = 10;
        int a = 4;
        int a_k = 1;

        for (int i = 0; i < k; i++) {
            //  hash=hash*(int)Math.pow(a,i)+asInt.get(i);
            hash = hash + asInt.get(i) * (int) Math.pow(a, k - i - 1);

        }

        Set<Integer> seen = new HashSet<>();
        seen.add(hash);
        int i = 1;
        int j = k;
        while (j < asInt.size()) {
            //  hash = hash-(asInt.get(i-1)+(int) Math.pow(a,i-1))+(asInt.get(j)+(int)Math.pow(4,j));
            hash = (hash - asInt.get(i - 1) * (int) Math.pow(4, 9)) * 4 + asInt.get(j);
            if (seen.contains(hash)) {
                output.add(s.substring(i, j + 1));
            } else {
                seen.add(hash);
            }
            j++;
            i++;
        }
        return output;
    }

    public static int[] findMaxSlidingWindow(int[] nums, int w) {

        // Replace this placeholder return statement with your code
        int n = nums.length;
        int[] output = new int[n - w + 1];
        int i = 0;
        int j = 0;
        int k = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        while (j < n) {
            while (!queue.isEmpty() && nums[j] >= queue.getFirst()) {
                queue.removeFirst();
            }
            while (!queue.isEmpty() && nums[j] >= queue.getLast()) {
                queue.removeLast();
            }
            queue.add(nums[j]);
            if (j - i + 1 < w) {
                j++;
                continue;
            } else if (j - i + 1 == w) {
                output[k++] = queue.peek();
                if (nums[i] == queue.peek()) {
                    queue.removeFirst();
                }
                i++;
                j++;
            }
        }
        return output;
    }

    //Minimum Window Subsequence
    public static String minWindow(String s, String t) {

        int j = 0;
        int k = 0;
        int minLength = Integer.MAX_VALUE;
        int startIndex = -1;
        int endIndex = -1;
        while (j < s.length()) {
            if (s.charAt(j) == t.charAt(k)) {
                k++;
            }
            if (k == t.length()) {
                k--;
                int start = j;
                int end = j;
                while (k >= 0) {
                    if (s.charAt(start) == t.charAt(k)) {
                        k--;
                    }
                    start--;
                }
                start++;
                if (end - start + 1 < minLength) {
                    minLength = end - start + 1;
                    startIndex = start;
                    endIndex = end;
                }
                j = start;
                k = 0;
            }

            j++;
        }
        if (startIndex == -1) {
            return "";
        }

        return s.substring(startIndex, endIndex + 1);
    }

    //Longest Repeating Character Replacement
    public static int longestRepeatingCharacterReplacement(String s, int k) {
        int i = 0;
        int j = 0;
        int maxLength = Integer.MIN_VALUE;
        int mostFreqElement = 0;
        Map<Character, Integer> map = new HashMap<>();

        while (j < s.length()) {
            map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) + 1);
            mostFreqElement = Math.max(mostFreqElement, map.get(s.charAt(j)));

            if (j - i + 1 - mostFreqElement <= k) {
                maxLength = Math.max(maxLength, j - i + 1);
            } else if (j - i + 1 - mostFreqElement > k) {
                while (j - i + 1 - mostFreqElement > k) {
                    map.put(s.charAt(i), map.get(s.charAt(i)) - 1);
                    i++;
                }
                if (j - i + 1 - mostFreqElement <= k) {
                    maxLength = Math.max(maxLength, j - i + 1);

                }

            }
            j++;
        }
        return maxLength;
    }
    //Frequency of the Most Frequent Element
    public static int maxFrequency(int[] nums, int k) {

        // Replace this placeholder return statement with your code
        int i=0;
        int j=0;
        int currSum = 0;
        int maxFrequency=Integer.MIN_VALUE;
        Arrays.sort(nums);
        while (j<nums.length){
            currSum+=nums[j];
            if((j-i+1)*nums[j]-currSum<=k){
                maxFrequency=Math.max(maxFrequency,j-i+1);
            }else if((j-i+1)*nums[j]-currSum>k){
                while ((j-i+1)*nums[j]-currSum>k){
                    currSum-=nums[i];
                    i++;
                }
                if((j-i+1)*nums[j]-currSum<=k) {
                    maxFrequency = Math.max(maxFrequency, j - i + 1);
                }
            }
            j++;
        }
        return maxFrequency;
    }
}
