package com.gyan.algorithm.dynamicprogramming.v1;

import java.util.ArrayList;
import java.util.List;

public class Recursion {

    //generate all subset of given string
    public static void solve1V1(String str, int n,String tempAns, List<String> output){

        if(n == 0){
            output.add(tempAns);
            return;
        }

        solve1V1(str,n-1,tempAns,output);
        solve1V1(str,n-1,tempAns+str.charAt(n-1),output);
    }

    //generate all subset of given string
    public static void solve1V2(String str, int n,List<Character> tempAns, List<List<Character>> output){

        if(n == 0){
            output.add(new ArrayList<>(tempAns));
            return;
        }

        solve1V2(str,n-1,tempAns,output);
        tempAns.add(str.charAt(n-1));
        solve1V2(str,n-1,tempAns,output);
        tempAns.remove(tempAns.size()-1);
    }

    //permutation with spaces
    public static void solve2V1(String str,int n,String output){
        if(n==1){
            System.out.println(str.charAt(n-1)+output);
            return;
        }
        solve2V1(str,n-1,str.charAt(n-1)+output);
        solve2V1(str,n-1,"_"+str.charAt(n-1)+output);
    }

    //letter case permutation
    public static void solve3V1(String str,int n,String output){
        if(n==0){
            System.out.println(output);
            return;
        }
        if(Character.isDigit(str.charAt(n-1))){
            solve3V1(str,n-1,str.charAt(n-1)+output);
        }else{
            solve3V1(str,n-1,Character.toUpperCase(str.charAt(n-1))+output);
            solve3V1(str,n-1,Character.toLowerCase(str.charAt(n-1))+output);
        }
    }
    //balanced parenthesis
    public static void solve4V1(int opening,int closing,String output){
        if(opening == 0 && closing == 0){
            System.out.println(output);
            return;
        }

        if(opening>0) {
            solve4V1(opening-1,closing,output+"(");
        }
        if(closing>opening){
            solve4V1(opening,closing-1,output+")");
        }
    }

    //no's 1 greater than 0's
    public static void solve5V1(int ones,int zeros,int n,String output){
        if(ones+zeros== n){
            System.out.println(output);
            return;
        }

        if(ones<n) {
            solve5V1(ones+1,zeros,n,output+"1");
        }
        if(zeros<ones){
            solve5V1(ones,zeros+1,n,output+"0");
        }
    }

    //josephus problem
    public static int solve6V1(List<Integer> soldiers,int k,int killerIndex){
        if(soldiers.size()==1)
            return soldiers.get(0);

        int killedIndex = (killerIndex+k)%soldiers.size();
        soldiers.remove(killedIndex);
       return solve6V1(soldiers,k,killedIndex);
    }
}
