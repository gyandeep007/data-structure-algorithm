package com.gyan.datastructure.tree;

public class TreeApp {
    public static void main(String[] args) {
        TreeNode<Integer> node1 = new TreeNode<>(10);
        TreeNode<Integer> node2 = new TreeNode<>(20);
        TreeNode<Integer> node3 = new TreeNode<>(30);
        TreeNode<Integer> node4 = new TreeNode<>(40);
        TreeNode<Integer> node5 = new TreeNode<>(50);
        TreeNode<Integer> node6 = new TreeNode<>(60);

        node1.setLeft(node2);
        node1.setRight(node3);
        node2.setLeft(node4);
        node3.setRight(node5);
        node5.setRight(node6);
    }
}
