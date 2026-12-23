package com.gyan.algorithm.graph.mst;

import java.util.HashMap;
import java.util.Map;

public class DisjointSet {
    private Map<Character,Character> parent ;

    public DisjointSet(int n) {
        parent = new HashMap<>(n);
        for (int i=0;i<n;i++){
            char vertex = intIndexToCharIndex(i);
            parent.put(vertex,vertex);
        }
    }

    public char find(char vertex){
        if(parent.get(vertex)==vertex)
            return vertex;

        return find(parent.get(vertex));
    }

    public void union(char vertex1,char vertex2){
        char vertex1Parent = find(vertex1);
        char vertex2Parent = find(vertex2);
        parent.put(vertex1Parent,vertex2Parent);
    }

    private static int charIndexToIntIndex(char index){
        index = Character.toLowerCase(index);
        return index - 'a';
    }
    private static char intIndexToCharIndex(int index){
        return Character.toUpperCase((char)(index+97));
    }

}
