package com.gyan.problemsolving.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Recursion {

    // josephus problem
    public static int solve1(List<Integer> list,int start,int k){
        if(list.size() == 1)
            return list.get(0);

        int killedIndex = (start+k-1)%list.size();
        list.remove(killedIndex);
        return solve1(list,killedIndex,k);
    }

    //iterative way
    public static int solve2(int N,int k){
        int i=1;
        int ans = 0;
        while (i<=N){
            ans = (ans+k)%i;
            i++;
        }
        return ans+1;
    }

    public static void solve3(int n,int oneCount ,int zeroCount,String output){
        if(n == zeroCount+oneCount){
            System.out.println(output);
            return;
        }
        solve3(n,oneCount+1,zeroCount,output+"1");
        if(oneCount > zeroCount){
            solve3(n,oneCount,zeroCount+1,output+"0");
        }
    }

    public static void solve4(int openCount,int closeCount,String output){
        if(openCount == 0 && closeCount == 0){
            System.out.println(output);
            return;
        }
        if(openCount>0)
            solve4(openCount-1,closeCount,output+"(");
        if(closeCount>openCount)
            solve4(openCount,closeCount-1,output+")");
    }

    public static void solve5(String word,int startIndex,String output){
        if(startIndex == word.length()){
            System.out.println(output);
            return;
        }

        solve5(word,startIndex+1,output+word.charAt(startIndex));
        solve5(word,startIndex+1,output+Character.toUpperCase(word.charAt(startIndex)));
    }

    //kth symbol grammar
    public static int solve6(int n, int k) {
        if(n==1 && k==1)
        return 0;

        int mid = (int)(Math.pow(2,n-1))/2;
        if(k<= mid)
            return solve6(n-1,k);
        else
            return solve6(n-1,k-mid)==0?1:0;

    }

    //tower of hanoi
    public static void solve7(int n,char source,char aux,char destination){
        if(n==0)
            return;
        solve7(n-1,source,destination,aux);
        System.out.println("move "+n+" disc from "+source+" to "+destination);
        solve7(n-1,aux,source,destination);
    }

    //print all permutation
    public static void solve8(char[] str,int start,List<List<Character>> output){
        if(start == str.length-1){
          List<Character> temp = new ArrayList<>();
          for(char c:str){
              temp.add(c);
          }
          output.add(temp);
          return;
        }

        for(int i=start;i<str.length;i++){
            swap(str,start,i);
            solve8(str,start+1,output);
            swap(str,i,start);
        }
    }

    public static void swap(char[] str,int i,int j){
        char temp = str[i];
        str[i] = str[j];
        str[j] = temp;
    }
}
