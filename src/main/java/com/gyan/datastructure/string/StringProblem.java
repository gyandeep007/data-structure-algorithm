package com.gyan.datastructure.string;

import java.util.*;
import java.util.stream.Collectors;

public class StringProblem {

    public static boolean solve1(String str){
        int start=0;
        int end = str.length()-1;
     
       while (start<end){
           if(str.charAt(1) != str.charAt(end))
               return true;

           start++;
           end--;
       }
       return false;
    }

    public static boolean solve2(String originalString,String subSequence){

        int j=0;
        for (int i = 0; i <originalString.length() && j<subSequence.length() ; i++) {
            if(originalString.charAt(i) == subSequence.charAt(j))
                j++;
        }
        return j==subSequence.length();
    }

    public static boolean solve2V1(String s1,int n1,String s2,int n2){
        if(n1==0 || n2== 0)
            return false;
        if(s1.charAt(n1-1) == s2.charAt(n2-1))
            return solve2V1(s1,n1-1,s2,n2-1);
        else
            return solve2V1(s1,n1-1,s2,n2);
    }

    //anagram
    //1. each character in s1 string should also present in s2 string
    //2. frequency of each character should be same in both string
    //3. order can be different

    //naive solution
    public static boolean solve3(String s1,String s2){
        char[] c1 = s1.toCharArray();
        Arrays.sort(c1);
        String s11 = new String(c1);
        char[] c2 = s2.toCharArray();
        Arrays.sort(c2);
        String s22 = new String(c1);
        return s11.equals(s22);
    }

    public static boolean solve3V1(String s1,String s2){
        if(s1.length() != s2.length())
            return false;

        int[] bucket = new int[26];
        for (int i = 0; i <s1.length() ; i++) {
            bucket[s1.charAt(i)-'a']++;
            bucket[s2.charAt(i)-'a']--;
        }

        for (int i = 0; i <bucket.length ; i++) {
            if(bucket[i] != 0)
                return false;
        }
        return true;
    }

    //pattern searching algorithm
    //1. naive pattern searching O((n-m+1)*m)
    public static void solve4V1(String text,String pat){
        int n = text.length();
        int m = pat.length();
        for (int i = 0; i <= n-m ; i++) {
            int j=0;
            for (j = 0;j<m;j++) {
                if(text.charAt(i+j) != pat.charAt(j))
                    break;
            }
          if(j == m) {
              System.out.println("starting index of matching " + i);
          }
        }
    }
    //2. improved naive pattern matching when pattern has distinct character O(n)
     public static void solve4V2(String text,String pat){
        int n = text.length();
        int m = pat.length();
         for (int i = 0; i <=n-m ;) {
             int j=0;
             for(j=0;j<m;j++){
                 if(pat.charAt(j) != text.charAt(i+j))
                     break;
             }
             if(j==m)
                 System.out.println("starting index of matching " + i);
             if(j==0)
                 i++;
             else
                 i=j+i;
         }
     }

     //check if string s1 is rotation of string s2
    public static boolean solve5(String s1,String s2){
        if(s1.length() != s2.length())
            return false;
        return (s1+s2).indexOf(s2)!=-1?true:false;
    }

    //anagram search
    public static boolean areAnagram(String text,String pat){
        int n = text.length();
        int m = pat.length();
        for (int i = 0; i <= n-m ; i++) {
            if(isPresent(text,pat,i)){
                return true;
            }
        }
        return false;
    }

    private static boolean isPresent(String text, String pat, int i) {
        int[] bucket = new int[26];
        for (int j = 0; j <pat.length() ; j++) {
            bucket[text.charAt(i+j)-'a']++;
            bucket[pat.charAt(j)-'a']--;
        }
        for (int j = 0; j < bucket.length ; j++) {
            if(bucket[j] !=0)
                return false;
        }
        return true;
    }

    //group anagrams
    public static List<List<String>> groupAnagram(String[] words){
        Arrays.sort(words);
        Map<String,List<String>> map = new HashMap<>();
        for (String word:words){
            char[] charArray = word.toCharArray();
            Arrays.sort(charArray);
            String sortedWord = new String(charArray);
            if(map.containsKey(sortedWord)){
                map.get(sortedWord).add(word);
            }else {
                map.put(sortedWord, new ArrayList<>(Arrays.asList(word)));
            }
        }
        List<List<String>> groups = new ArrayList<>(map.values());
//        for (Map.Entry<String, List<String>> item:map.entrySet()){
//            groups.add(item.getValue());
//        }
        return groups;
    }

    //underscorify string
    public static String underScorifySubstring(String text,String pattern){
        List<List<Integer>> locations = collapse(text,pattern);
       int locationIdx = 0;
       int stringIdx = 0;
       boolean inBetweenUnderscore=false;
       int i=0;
       StringBuilder sb = new StringBuilder();
       while (stringIdx<text.length() && locationIdx < locations.size()){
           if(stringIdx == locations.get(locationIdx).get(i)){
               sb.append("_");
               inBetweenUnderscore = !inBetweenUnderscore;
               if(!inBetweenUnderscore)
                   locationIdx+=1;
               i=i==0?1:0;

           }
           sb.append(text.charAt(stringIdx));
           stringIdx+=1;
       }

       if(locationIdx< locations.size())
           sb.append("_");
       else if(stringIdx<text.length())
           sb.append(text.substring(stringIdx));

        return sb.toString();
    }

    public static List<List<Integer>> collapse(String text,String pattern){
        List<List<Integer>> locations = getLocation(text,pattern);
        for (int i= locations.size()-1;i>0;i--){
            if(locations.get(i).get(0)<=locations.get(i-1).get(1)){
                locations.get(i-1).set(1,locations.get(i).get(1));
                locations.remove(i);
            }
        }
        return locations;
    }

    public static List<List<Integer>> getLocation(String text,String pattern){
        int idx=0;
        List<List<Integer>> locations = new ArrayList<>();
        while (idx<text.length()){
            int nextIdx = text.indexOf(pattern,idx);
            if(nextIdx !=-1) {
                List<Integer> location = Arrays.asList(nextIdx, nextIdx + pattern.length());
                idx = nextIdx + 1;
                locations.add(location);


            }else {
                break;
            }
        }
        return locations;
    }

    //pattern matcher
    public static boolean solve11(String pattern,String text){
        if(pattern.length()>text.length())
            return false;

        List<Character> newPattern = getNewPattern(pattern);


        Map<Character,Integer> countMap = new HashMap<>();
        Map<Character,Integer> startPosition = new HashMap<>();


        fill(pattern,countMap,startPosition);
        int i=1;
        while (i<text.length()){
            int lenX = i;
            int lenY = (text.length()-(4*lenX))/2;
            int startX = startPosition.get('x');
            int startY = startPosition.get('y');
            String x = text.substring(startX,lenX);
            String y = text.substring(2*lenX,2*lenX+lenY);
            StringBuilder generateText = new StringBuilder();
            int j=0;
            while (j<pattern.length()){
                if(pattern.charAt(j) == 'x'){
                    generateText.append(x);
                }else{
                    generateText.append(y);
                }
                j++;
                }
              if(generateText.toString().equals(text))
                  return true;
              i++;
            }
        return false;
        }


    public static List<Character> getNewPattern(String pattern){
        List<Character> newPattern  = pattern.chars().mapToObj(ch->(char)ch).collect(Collectors.toList());

        if(newPattern.get(0) == 'x')
            return newPattern;
        else
            return newPattern.stream().map(character -> character.equals('x')?'y':'x').collect(Collectors.toList());

    }
    public static void fill(String pattern,Map<Character, Integer> countMap,Map<Character, Integer> startPosition){
        for (int i = 0; i <pattern.length() ; i++) {
            char ch = pattern.charAt(i);
            countMap.put(ch,countMap.getOrDefault(ch,0)+1);
            startPosition.putIfAbsent(ch,i);
        }
    }

    public static String canonical(String input){
        Map<Character,Integer> map = new HashMap<>();
        int val=0;
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<input.length();i++){
            char c = input.charAt(i);
            if(map.containsKey(c)){
                sb.append(map.get(c));
            }else{
                val++;
                map.put(c,val);
                sb.append(val);
            }
        }
        return sb.toString();
    }

    //print string by deleting one character
    public static void solve17(String input){
        for (int i=0;i<input.length();i++){
            System.out.println("after deleting "+input.charAt(i)+" updated string is "+input.substring(0,i)+input.substring(i+1));
        }
    }
    public static boolean solve18(String input,int start,int end,int k){
        if(start>=end)
            return true;
        if(input.charAt(start) == input.charAt(end))
            return solve18(input,start+1,end-1,k);
        if(k>0)
            return solve18(input,start+1,end,k-1)||solve18(input,start,end-1,k-1);
        return false;
    }

    public static String getSmallerString(String s1,String s2){
        int idx1=0;
        int idx2=0;
        while (idx1<s1.length() && idx2<s2.length()){
            if(s1.charAt(idx1)<s2.charAt(idx2))
                return s1;
            else if(s2.charAt(idx2)<s1.charAt(idx1))
                return s2;
            else
                idx1++;
                idx2++;
        }
        if(idx1==s1.length())
            return s1;
        if(idx2 == s2.length())
            return s2;
        return null;
    }

    private static boolean isPalindrome(String input){
        int i=0;
        int j=input.length()-1;
        while (i<j){
            if(input.charAt(i) != input.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    //wap to convert shifted string
    public static String solve19(String input){
        int m = input.charAt(0)-'a';
        StringBuilder sb = new StringBuilder();
        for (char c:input.toCharArray()){
            char shiftedChar = (char)('a'+(c-'a'-m+26)%26);
            sb.append(shiftedChar);
        }
        return sb.toString();
    }

    //group shifted strings
    public static Map<String,List<String>> solve20(String[] words){
        Map<String,List<String>> map = new HashMap<>();
        for (String word:words){
            String canonicalForm = solve19(word);
            map.putIfAbsent(canonicalForm,new ArrayList<>());
            map.get(canonicalForm).add(word);
        }
        return map;
    }

    public static int longestBalanceParenthesisV1(String input){
        Stack<Integer> stack = new Stack<>();
        int maxLength = Integer.MIN_VALUE;
        int open=0;
        int close =0;
        stack.push(0);
        for (char c:input.toCharArray()){
            if(c == '('){
                stack.push(0);
                open++;
            }else{
                if(open>0){
                    int child = stack.pop()+2;
                    int parent = stack.pop()+child;
                    maxLength = Math.max(maxLength,parent);
                    stack.push(parent);
                    open--;
                }else{
                    stack.push(0);
                }
            }
        }
        return maxLength;
    }

    //decode ways
    public static int solve21(String input){
        int[] dp = new int[input.length()+1];
        dp[input.length()] = 1;
        for (int i= input.length()-1;i>=0;i--){
            if(inRange(String.valueOf(input.charAt(i)))){
                dp[i] = dp[i+1];
            }

            if(i+1<input.length() &&inRange(input.substring(i,i+2))){
                dp[i]=Math.max(dp[i],1+dp[i+2]);
            }
        }
        return dp[0];
    }

    public static boolean inRange(String input){
        int num = Integer.parseInt(input);
        return num>0 && num<=26;
    }

}
