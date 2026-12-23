package com.neetcode;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class TournamentWinner {

    public static String solve(String[][] tournaments,int[] winner){
        SortedMap<String,Integer> map = new TreeMap(Collections.reverseOrder());
        int i=0;
        for(String[] tournament:tournaments){
            map.put(tournament[1-winner[i]],map.getOrDefault(tournament[1-winner[i]],0)+1);
            i++;
        }
        return map.firstKey();
    }
}
