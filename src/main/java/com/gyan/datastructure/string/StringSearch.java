package com.gyan.datastructure.string;

import java.util.ArrayList;
import java.util.List;

public class  StringSearch {

    //naive search
    public static int naiveSearch(String text,String pattern){
        int m = text.length();
        int n = pattern.length();
        for (int i = 0; i <m-n+1 ; i++) {
           boolean found=true;
            for (int j = 0; j <n ; j++) {
                if(text.charAt(i+j) != pattern.charAt(j)) {
                    found = false;
                    break;
                }
            }
            if(found)
                return i;
        }
        return -1;
    }
    //string pattern search using robin-karp algorithm
    public static int robinKarpSearch(String text,String pattern){
        int m = text.length();
        int n = pattern.length();
        int d = 26;
        int q = 31;
        int hashText=0;
        int hashPattern=0;
        int h=1;
        //largest polynomial term
        for (int i = 0; i <n-1 ; i++) {
            h=(h*d)%q;
        }
        //calculate hash for pattern
        for (int i = 0; i <pattern.length() ; i++) {
            hashPattern = (d*hashPattern+pattern.charAt(i))%q;
            hashText = (d*hashText+text.charAt(i))%q;
        }

        for (int i = 0; i <m-n+1 ; i++) {
            if(hashText == hashPattern){
                int j;
                for (j=0;j<n;j++){
                    if(text.charAt(i+j)!=pattern.charAt(j)){
                        break;
                    }
                }
                if(j==pattern.length())
                    return i;
            }
            if(i<m-n) {
                hashText = ((hashText - text.charAt(i) * h) * d + text.charAt(i+n)) % q;
                // we might get negative value so we have to make sure the hash is positive
                if (hashText < 0) hashText += q;
            }
        }


        return -1;
    }
    public static int hash(String word){
        int d = 26;
        int q = 31;
        int n = word.length()-1;
        int hashValue=0;
        for (int i =0;i<word.length(); i++) {
          hashValue =hashValue+(getAscii(word.charAt(i))*(int)Math.pow(d,n));
          n--;
        }
        return hashValue%q;
    }

    public static int getAscii(char ch){
        return ch-'A'+1;
    }

    //KMP algorithm
    public static int[] createPartialTable(String pattern){
        int[] table = new int[pattern.length()];
        int i=1;
        int prefixCounter = 0;
        while (i<pattern.length()){
            if(pattern.charAt(i) == pattern.charAt(prefixCounter)){
                prefixCounter = prefixCounter+1;
                table[i] = prefixCounter;
                i++;
            }else{
                if(prefixCounter != 0){
                    prefixCounter = table[prefixCounter-1];
                }else{
                    table[i] = prefixCounter;
                    i++;
                }
            }
        }
        return table;
    }

    public static int KMP(String text,String pattern){
        int[] table = createPartialTable(pattern);

        int j=0;
        int i=0;
        while( i <text.length() ) {
            if(text.charAt(i) == pattern.charAt(j)){
                j++;
                i++;
            }else{
                if(j>0){
                    j=table[j-1];
                }else{
                    i++;
                }
            }
            if(j==pattern.length())
                return i-j;
        }

        return -1;
    }


    public static List<String> generateSubstring(String s){
        List<String> list = new ArrayList<>();

        for (int i=0;i<s.length();i++){
            for (int j = i; j <s.length() ; j++) {
                list.add(s.substring(i,j+1));
            }
        }
        return list;
    }

    public static List<String> generateSubstringV1(String s) {
        List<String> list = new ArrayList<>();
        for (int length=1;length<=s.length();length++){
            for (int i=0;i<=s.length()-length;i++){
                list.add(s.substring(i,i+length));
            }
        }
        return list;
    }

}
