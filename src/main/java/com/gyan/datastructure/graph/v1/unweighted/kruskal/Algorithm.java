package com.gyan.datastructure.graph.v1.unweighted.kruskal;

import com.gyan.datastructure.disjointset.DisjointSet;
import com.gyan.datastructure.disjointset.DisjointSetByRank;
import com.gyan.datastructure.disjointset.SimpleDisjointSet;

import java.util.List;
import java.util.PriorityQueue;

public class Algorithm {

    public static int solve(List<EdgeInfo> edges,int vertices){
        DisjointSet set = new DisjointSetByRank(vertices);
        PriorityQueue<EdgeInfo> queue = new PriorityQueue<>();
        for (EdgeInfo i:edges
             ) {
            queue.add(i);
        }

        int i=0;
        int res=0;
        while (i<vertices-1){
          EdgeInfo edgeInfo=  queue.poll();
        int x= set.find(edgeInfo.source);
        int y= set.find(edgeInfo.destination);
        if(x != y){
            res +=edgeInfo.weight;
            set.union(x,y);
            i++;
        }

        }
        return res;
    }
}
