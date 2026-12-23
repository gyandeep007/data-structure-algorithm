package com.gyan.datastructure.disjointset;

public interface DisjointSet {
    boolean union(int x, int y);
    int find(int x);
}
