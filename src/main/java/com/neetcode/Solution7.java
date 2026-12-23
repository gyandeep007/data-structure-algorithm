package com.neetcode;

import com.gyan.datastructure.tree.v2.bst.Node;

import java.util.Collections;
import java.util.List;

public class Solution7 {

    public static void solve1(Node root,int ans,List<Integer> result){
        if(root == null){
            return ;
        }
        ans+=root.data;
        if(root.left == null && root.right == null){
            result.add(ans);
            return ;
        }

        if(root.left != null){
            solve1(root.left,ans,result);
        }
        if(root.right != null){
            solve1(root.right,ans,result);
        }

    }
}
