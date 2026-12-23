package com.neetcode;

import com.gyan.datastructure.tree.v2.bst.Node;

import java.util.ArrayDeque;
import java.util.Queue;

public class Solution8 {

    public static int solve1(Node root){
        int totalDepth = 0;
        int depth =0;
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (true){
            int count = queue.size();
            if(count == 0){
                return totalDepth;
            }
            while (count>0){
                Node current = queue.poll();
                totalDepth+=depth;
                count--;
                if(current.left != null){
                    queue.add(current.left);
                }
                if(current.right != null){
                    queue.add(current.right);
                }
            }
            depth++;
        }
    }

    //using dfs
    public static int solve2(Node root,int d){
        if(root == null){
            return 0;
        }

        int leftDepth = solve2(root.left,d+1);
        int rightDepth = solve2(root.right,d+1);
        return d+leftDepth+rightDepth;

    }
}
