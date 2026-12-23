package com.gyan.datastructure.disjointset;

public class SimpleDisjointSet implements DisjointSet{
    int[] parent;

    public SimpleDisjointSet(int numberOfElement){
        parent = new int[numberOfElement];
        for (int i = 0; i <numberOfElement ; i++) {
            parent[i] = i;
        }
    }

    public int find(int x){
        if(parent[x] == x)
            return x;
        return find(parent[x]);
    }

    public boolean union(int x, int y){

        int xParent = find(x);
        int yParent = find(y);
        if(xParent == yParent){
            return false;
        }
        parent[yParent] = xParent;
        return true;
    }
}
