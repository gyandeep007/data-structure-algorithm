package com.gyan.datastructure.graph.v1.unweighted.kruskal;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmTest {

    @Test
    void solve() {

        List<EdgeInfo> edgeInfoList = new ArrayList<>();
        edgeInfoList.add(new EdgeInfo(0,1,10));
        edgeInfoList.add(new EdgeInfo(0,2,8));
        edgeInfoList.add(new EdgeInfo(1,2,5));
        edgeInfoList.add(new EdgeInfo(1,3,3));
        edgeInfoList.add(new EdgeInfo(2,3,4));
        edgeInfoList.add(new EdgeInfo(2,4,12));
        edgeInfoList.add(new EdgeInfo(3,4,15));
        int solve = Algorithm.solve(edgeInfoList, 5);
        System.out.println(solve);
    }

    @Test
    void print(){
      //  int i = 'a';
        for (int i = 'a'; i < 'a'+26 ; i++) {
            System.out.println(i);
        }
    }
}
