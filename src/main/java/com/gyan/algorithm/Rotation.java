package com.gyan.algorithm;

import com.gyan.datastructure.tree.BinarySearchTree;
import com.gyan.datastructure.tree.BinaryTree;
import com.gyan.datastructure.tree.TreeNode;

import java.util.TreeSet;

public class Rotation {


    public static TreeNode<Integer> leftRotate(TreeNode<Integer> node){
        TreeNode<Integer> right = node.getRight();
        node.setRight(null);

        right.setLeft(node);
        return right;
    }

    public static void main(String args[]){
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        System.out.println("Level order printing start");
        BinaryTree.printLevelOrder(tree.root);
        System.out.println("Level order printing end");
         leftRotate(tree.root);
        System.out.println("Level order printing start");
        BinaryTree.printLevelOrder(tree.root);
        System.out.println("Level order printing end");

    }

}
