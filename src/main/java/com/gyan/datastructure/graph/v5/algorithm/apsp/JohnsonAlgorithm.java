package com.gyan.datastructure.graph.v5.algorithm.apsp;

import java.util.*;

public class JohnsonAlgorithm {
    //apsp  all pair shortest path
    //steps
    //1. convert the negative weighted graph into positive weighted graph using bellman ford
    //2. apply dijkstra algorithm from each vertex
    // time complexity   V^2logE+EV


        public static int sumOfLeafNodes(List<Integer> preArr, List<Integer> postArr) {

            Set<Integer> usedNumber = new HashSet<>();

            Map<Integer,Integer> postMapLookup = new HashMap<>();

            for(int i=0;i<postArr.size();i++){
                postMapLookup.put(postArr.get(i), i);
            }


            int sum = 0;
            for(int i=0;i<preArr.size();i++){

                int leftIndex = i+1;
                // int left = ;
                boolean add = false;

                if(leftIndex>=preArr.size()||usedNumber.contains(preArr.get(leftIndex))){
                    sum+=preArr.get(i);
                    add =true;
                }


                int rightIndex = postMapLookup.get(preArr.get(i))-1;


                if(rightIndex<0||usedNumber.contains(postArr.get(rightIndex))
                ){
                    if(!add){
                        sum+=preArr.get(i);
                    }
                }






                usedNumber.add(preArr.get(i));
                if(leftIndex<preArr.size()){
                    usedNumber.add(preArr.get(leftIndex));
                }
                if(rightIndex>=0){
                    usedNumber.add(postArr.get(rightIndex));
                }


            }

            return sum;

        }
}
