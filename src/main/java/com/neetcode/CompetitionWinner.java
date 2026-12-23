package com.neetcode;

import java.util.HashMap;
import java.util.Map;

public class CompetitionWinner {

    public static String solve(String[][] competitions,int[] results){
        Map<String,Integer> map = new HashMap<>();
        String currentBestTeam = "";
        map.put(currentBestTeam,0);
        for (int i=0;i<competitions.length;i++){
            int result = results[i];
            String winningTeam = result == 0 ?competitions[i][1]:competitions[i][0];
            updateScore(winningTeam,3,map);
            if(map.get(winningTeam)>map.get(currentBestTeam)){
                currentBestTeam = winningTeam;
            }
        }
        return currentBestTeam;
    }

    private static void updateScore(String winningTeam, int i, Map<String, Integer> map) {
        if(!map.containsKey(winningTeam)){
            map.put(winningTeam,0);
        }

        map.put(winningTeam,map.get(winningTeam)+3);
    }
}
