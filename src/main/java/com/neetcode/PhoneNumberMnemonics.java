package com.neetcode;

import java.util.*;

public class PhoneNumberMnemonics {

    static Map<Character, List<Character>> table = new HashMap<>();

    static void initialize(){
        List<Character> val0 = Arrays.asList('0');
        List<Character> val1 = Arrays.asList('1');
        List<Character> val2 = Arrays.asList('a','b','c');
        List<Character> val3 = Arrays.asList('d','e','f');
        List<Character> val4 = Arrays.asList('g','h','i');
        List<Character> val5 = Arrays.asList('j','k','l');
        List<Character> val6 = Arrays.asList('m','n','o');
        List<Character> val7 = Arrays.asList('p','q','r','s');
        List<Character> val8 = Arrays.asList('t','u','v');
        List<Character> val9 = Arrays.asList('w','x','y','z');
     table.put('0',val0);
     table.put('1',val1);
     table.put('2',val2);
     table.put('3',val3);
     table.put('4',val4);
     table.put('5',val5);
     table.put('6',val6);
     table.put('7',val7);
     table.put('8',val8);
     table.put('9',val9);
    }


    public static void solve(String str,int index,String partialSol,List<String> output){
        if(index == str.length()){
            output.add(partialSol);
            return;
        }

//        if(str.charAt(index) == '0' || str.charAt(index) == '1'){
//            solve(str,index+1,partialSol+table.get(str.charAt(index)).get(0),output);
//            return;
//        }

        for (char c:table.get(str.charAt(index))){
            solve(str,index+1,partialSol+c,output);
        }

    }
}
