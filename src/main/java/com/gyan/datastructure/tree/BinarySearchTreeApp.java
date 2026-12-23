package com.gyan.datastructure.tree;

public class  BinarySearchTreeApp {
    public static void main(String[] args) {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        tree.insertIterative(45);
        tree.insertIterative(10);
        tree.insertIterative(90);
        tree.insertIterative(7);
        tree.insertIterative(12);
        tree.insertIterative(50);


        BinaryTree.printLevelOrder(tree.root);
        tree.delete(45);
        System.out.println();
        BinaryTree.printLevelOrder(tree.root);
//        int key=7;
//        System.out.println("searching for "+key);
//        System.out.println(key+" found : "+(tree.searchIterative(key)==null?false:true));
//
//        System.out.println("deleting 1 from tree");
//        tree.delete(1);
//        BinaryTree.inOrder(tree.root);
//        System.out.println("deleting 1 from tree");
//        tree.delete(7);
//        BinaryTree.inOrder(tree.root);
    }
}
