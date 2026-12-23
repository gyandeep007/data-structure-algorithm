package com.google.competitive.string;

import java.util.ArrayList;
import java.util.List;

public class SubStringProblem {

    //using start-end
    public static List<String> generateAllSubString(String s){
        List<String> substrings = new ArrayList<>();
        for (int start=0;start<s.length();start++){
            for (int end=start+1;end<s.length()+1;end++){
                try {
                    substrings.add(s.substring(start, end));
                }catch (StringIndexOutOfBoundsException e){
                    System.out.println("exception occured for "+start+":"+end);
                }
            }
        }
        return substrings;
    }
    public static List<String> generateAllSubStringV1(String s){
        List<String> substrings = new ArrayList<>();
        for (int i=1;i<=s.length();++i){
            for (int start=0;start+i<=s.length();++start){
                substrings.add(s.substring(start,start+i ));
            }
        }
        return substrings;
    }
}
