package com.gyan.algorithm.recursion;

import java.util.*;

public class Subset {
    // finding all subset of a given string
    public static void solve1(String input,int pos,String output){
        if(pos == input.length()){
            System.out.println("{"+output+"}");
            return;
        }
        solve1(input, pos + 1, output);

        solve1(input,pos+1,output+input.charAt(pos));
    }

    // find all unique subset of given string
    public static void solve2(String input, int pos, String output, Set<String> list){

        if(pos == input.length()){
            if(!list.contains(output)){
                list.add(output);
                System.out.println("{"+output+"}");
            }
            return;
        }

        solve2(input,pos+1,output,list);
        solve2(input,pos+1,output+input.charAt(pos),list);
    }
     // print with space
    public static void solve3(String input,int pos,String output){
        if(pos == input.length()){
            System.out.println("{"+output+"}");
            return;
        }

        if(output.length() == 0){
            solve3(input,pos+1,output+input.charAt(pos));
        }else{

            solve3(input,pos+1,output+input.charAt(pos));
            solve3(input,pos+1,output+" "+input.charAt(pos));
        }
    }
   // print with case change
    public static  void solve4(String input,int pos,String output){
        if(pos == input.length()){
            System.out.println("{"+output+"}");
            return;
        }

        solve4(input,pos+1,output+input.charAt(pos));
        solve4(input,pos+1,output+Character.toUpperCase(input.charAt(pos)));
    }
    // print with digit included
    public static void solve5(String input,int pos,String output){
        if(pos == input.length()){
            System.out.println("{"+output+"}");
            return;
        }

        if(Character.isDigit(input.charAt(pos))){
            solve5(input,pos+1,output+input.charAt(pos));
        }else{
            solve5(input,pos+1,output+input.charAt(pos));
            solve5(input,pos+1,output+changeCase(input.charAt(pos)));
        }
    }
    // generate all balance parenthesis
    public static void solve6(int opening,int closing,String output){
        if(opening == 0 && closing == 0){
            System.out.println("{"+output+"}");
            return;
        }
        if(opening > 0){
            solve6(opening-1,closing,output+"(");
        }
        if(closing > opening){
            solve6(opening,closing-1,output+")");
        }
    }
    // generate all binary number of n-digit in which number of 1's should be greater than number of 0's
    public static void solve7(int numberOfOne,int numberOfZero,int n,String output){
        if(n==0){
            System.out.println("{"+output+"}");
            return;
        }

            solve7(numberOfOne+1,numberOfZero,n-1,output+"1");

        if(numberOfOne > numberOfZero){
            solve7(numberOfOne,numberOfZero+1,n-1,output+"0");
        }
    }

    public static int solve8(List<Integer> list,int killerIndex,int k){
        if(list.size() == 1){
            return list.get(0);
        }

        int killedIndex = (killerIndex+k)%list.size();
        list.remove(killedIndex);
        return solve8(list,killedIndex,k);
    }

    public static int josephus(int n,int k){
        List<Integer> list = new ArrayList<>(n);
        for (int i = 1; i <=n ; i++) {
            list.add(i);
        }

        return solve8(list,0,--k);
    }
    public static char changeCase(char a){
        return Character.isUpperCase(a)?Character.toLowerCase(a):Character.toUpperCase(a);
    }
    public static void main(String[] args) {
        System.out.println("Last men : "+josephus(40,7));
    }



   }
