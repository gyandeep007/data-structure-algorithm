package com.gyan.datastructure.tree.v1.avl;

public class AvlTree {
    Node root;

    public void insert(int key){
        root = insert(root,key);
    }

    private Node insert(Node root, int key) {
        if(root == null)
            return new Node(key);
        if(root.data < key)
            root.right = insert(root.right,key);
        if(root.data>key)
            root.left = insert(root.left,key);

        root.height = updateHeight(root);
        root = fixInsertionViolation(root,key);
        return root;
    }

    private Node fixInsertionViolation(Node root,int key) {
        int balanceFactor = getBalanceFactor(root);
        if(balanceFactor >1){
            if(root.left.data<key){
                root.left = leftRotate(root.left);
            }
            root = rightRotate(root);
        }else if(balanceFactor < -1){
            if(root.right.data > key){
                root.right = rightRotate(root.right);
            }
            root = leftRotate(root);
        }
        return root;
    }

    public void delete(int key){
        root = delete(root,key);
    }

    private Node delete(Node root, int key) {
        if(root == null)
            return null;
        if(root.data < key)
            root.right = delete(root.right,key);
        else if(root.data > key)
            root.left = delete(root.left,key);
        else{
            if(root.left == null)
                return root.right;
            else if(root.right == null)
                return root.left;
            else {
                root.data = getPredecessor(root.left);
                root.left = delete(root.left, root.data);
            }

        }
        root.height = updateHeight(root);
        root=fixDeleteViolation(root);
        return root;
    }

    private Node fixDeleteViolation(Node node) {
      int balanceFactor = getBalanceFactor(node);
      if(balanceFactor > 1){
          if(getBalanceFactor(node.left) <0){
              node.left = leftRotate(node.left);
          }
          node = rightRotate(node);
      }else if(balanceFactor < -1){
          if(getBalanceFactor(node.right) > 0){
              node.right = rightRotate(node.right);
          }
          node = leftRotate(node);
      }
      return node;
    }

    private int getPredecessor(Node node) {
        int predecessor = node.data;
        while (node!= null){
            predecessor = node.data;
            node=node.right;
        }
       return predecessor;
    }

    //after right rotation left child will be new root
    private Node rightRotate(Node node){
        Node leftChild = node.left;
        root.left = leftChild.right;
        leftChild.right = root;
        root.height=updateHeight(root);
        leftChild.height = updateHeight(leftChild);
        return leftChild;
    }

    //after left rotate right child will be new root
    private Node leftRotate(Node node){
        Node rightChild = node.right;
        root.right = rightChild.left;
        rightChild.left = root;
        root.height = updateHeight(root);
        rightChild.height = updateHeight(rightChild);
        return rightChild;
    }

    private int getBalanceFactor(Node node){
        Node leftChild = node.left;
        Node rightChild = node.right;
        int leftHeight = leftChild == null?-1:leftChild.height;
        int rightHeight = rightChild == null?-1:rightChild.height;
        int balanceFactor = leftHeight-rightHeight;

        return balanceFactor ;
    }

    private int height(Node node){
        return node == null?-1:node.height;
    }

    private int updateHeight(Node node){
        return 1+Math.max(height(node.left),height(node.right));
    }

    public void print(){
        Node node = root;
        print(node);
    }

    private void print(Node node){
        if(node!=null){
            print(node.left);
            System.out.print(node.data+"-->");
            print(node.right);
        }
    }
}
