package com.neetcode;

import java.util.*;

public class UnderscorifyString {
    public static List<List<Integer>> getLocations(String input,String pattern){
        List<List<Integer>> locations = new ArrayList<>();
      //  int i=0;
        int idx=0;
        while (idx<input.length()){
            int index = input.indexOf(pattern,idx);
                if(index !=-1){
                    locations.add(Arrays.asList(index,index+pattern.length()));
                    idx=index+1;
                }else {
                    break;
                }
            }
        return locations;
        }

    public static List<List<Integer>> mergeLocation(List<List<Integer>> locations){
        List<List<Integer>> mergedLocation = new ArrayList<>();
        mergedLocation.add(locations.get(0));
        int index = 0;
        for (int i=1;i<locations.size();i++){
           if( mergedLocation.get(index).get(1)>=locations.get(i).get(0)){
                mergedLocation.get(index).set(1,Math.max(mergedLocation.get(index).get(1),
                                                  locations.get(i).get(1)));
            }else{
               mergedLocation.add(locations.get(i));
               index++;
           }
        }
        return mergedLocation;
    }

    public static String underscorifiy(String input,String pattern){
        List<List<Integer>> locations = getLocations(input,pattern);
        List<List<Integer>> mergedLocations = mergeLocation(locations);
        Set<Integer> finalLocations = new HashSet<>();
        for (List<Integer> location:mergedLocations){
            finalLocations.add(location.get(0));
            finalLocations.add(location.get(1));
        }
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<input.length();i++){
            if (finalLocations.contains(i)){
                sb.append("_");
            }
            sb.append(input.charAt(i));
        }
        return sb.toString();
    }

}
