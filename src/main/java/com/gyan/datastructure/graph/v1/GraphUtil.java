package com.gyan.datastructure.graph.v1;

import java.util.ArrayList;
import java.util.List;

public class GraphUtil {
    public static List<Character> convertToCharList(List<Integer> list){
        List<Character> chars = new ArrayList<>();
        for (int i = 0; i < list.size() ; i++) {
            chars.add(convertToChar(list.get(i)));
        }
        return chars;
    }


    public static char convertToChar(int i){
        return (char)(65+i);
    }
    public static int convertToInt(char i){
        return i;
    }
}
