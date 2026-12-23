package com.gyan.datastructure.disjointset;

public class DisjointSetByRank implements DisjointSet{
    private int[] parent;
    private int[] rank;

    public DisjointSetByRank(int numberOfElement){
        parent = new int[numberOfElement];
        rank = new int[numberOfElement];
        for (int i = 0; i <numberOfElement ; i++) {
            parent[i]=i;
            rank[i] = 1;
        }
    }
    @Override
    public boolean union(int x, int y) {
       int xParent = find(x);
       int yParent = find(y);
       if(xParent == yParent)
           return false;
       int xRank = rank[x];
       int yRank = rank[y];
       if(xRank==yRank) {
           parent[yParent] = xParent;
           rank[xRank]++;
       }else if(xRank > yRank){
           parent[yParent] = xParent;
       }else
           parent[xParent] = yParent;
       return true;
    }

    //adding path compression to optimize find operation
    @Override
    public int find(int x) {
        if(parent[x] == x)
            return x;

        parent[x] = find(parent[x]);
        return parent[x];
    }
}
