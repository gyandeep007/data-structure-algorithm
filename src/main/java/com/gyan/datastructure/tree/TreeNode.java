package com.gyan.datastructure.tree;

public class TreeNode<T extends Comparable> {
    private T data;
    TreeNode<T> left,right;

    public TreeNode(T data) {
        this.data = data;
        this.left = this.right =null;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public TreeNode<T> getLeft() {
        return left;
    }

    public void setLeft(TreeNode<T> left) {
        this.left = left;
    }

    public TreeNode<T> getRight() {
        return right;
    }

    public void setRight(TreeNode<T> right) {
        this.right = right;
    }
}
