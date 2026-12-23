package com.gyan.datastructure.segmenttree;

public class SegmentTree {

    int[] arr;
    int[] segmentTree;

    public SegmentTree(int[] arr){
        this.arr = arr;
        segmentTree = new int[4*arr.length];
        initialize();
    }


    private int buildSegmentTree(int start,int end,int rootIndex){
        if(start == end){
            segmentTree[rootIndex] = arr[start];
            return segmentTree[rootIndex];
        }

        int mid = (start+end)/2;
        segmentTree[rootIndex] = buildSegmentTree(start,mid,2*rootIndex+1) +
                                 buildSegmentTree(mid+1,end,2*rootIndex+2);
        return segmentTree[rootIndex];
    }
    public void initialize(){
        buildSegmentTree(0,arr.length-1,0 );
    }

    public int[] getSegmentTree(){
        return segmentTree;
    }

    public int getSum(int qs,int qe){
        return getSum(qs,qe,0,3,0);
    }
    private int getSum(int qs,int qe,int ss,int se,int si){

        if(se < qs || ss > qe)
            return 0;
        if(qs <= ss && qe >= se)
            return segmentTree[si];

        int mid = (ss+se)/2;
        return (getSum(qs,qe,ss,mid,2*si+1)+getSum(qs,qe,mid+1,se,2*si+2));
    }

    public void updateSum(int index,int value){
        int diff = value- arr[index];
        updateSum(index,diff,0,3,0);
    }

    private void updateSum(int index,int diff,int ss,int se,int si){
        if(index < ss || index > se)
            return;

        segmentTree[si]+=diff;
        if(se > ss){
            int mid = (ss+se)/2;
            updateSum(index,diff,ss,mid,2*si+1);
            updateSum(index,diff,mid+1,se,2*si+2);
        }
    }
}
