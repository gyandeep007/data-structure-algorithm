package com.gyan.datastructure.tree;

public class BinarySearchTree<T extends Comparable> {
   public TreeNode<T> root;


    //Recursive approach
    //a. Insertion in BST

    public void insert(T key){
       root= insertRecursive( root,key);

    }
    public void delete(T key){
      root=  deleteRecursive( root,key);

     }

    private TreeNode<T> deleteRecursive(TreeNode<T> root, T key) {
        if(root == null){
            return root;
        }
         if(key.compareTo(root.getData())<0)
             root.setLeft(deleteRecursive(root.getLeft(),key));

         else if(root.getData().compareTo(key)<0)
             root.setRight(deleteRecursive(root.getRight(),key));
         else{
             if(root.getLeft() == null)
                 return root.getRight();
             else if(root.getRight() == null)
                 return root.getLeft();
            // copy the inorder successor and delete the node
             root.setData(minValue(root.getRight()));
             root.setRight(deleteRecursive(root.getRight(), root.getData()));

         }
         return root;
    }
    private  T minValue(TreeNode<T> root){
        T minv = root.getData();
        while (root.left != null){
            minv = root.getLeft().getData();
            root = root.getLeft();
        }
        return minv;
    }
    private TreeNode<T> insertRecursive(TreeNode<T> root, T key) {
        if(root == null){
            root = new TreeNode<>(key);
            return root;
        }
        if(key.compareTo(root.getData())<0){
        root.setLeft(insertRecursive(root.getLeft(),key));
        }else if(root.getData().compareTo(key)<0){
            root.setRight(insertRecursive(root.getRight(), key));
        }
        return root;
    }

    //b. search in BST
    public TreeNode<Integer> searchRecursive(TreeNode<Integer> root,Integer key){
        if(root == null || root.getData().compareTo(key) == 0){
            return root;
        }

        if(key.compareTo(root.getData())<0){
            return searchRecursive(root.getLeft(),key);
        }else{
            return searchRecursive(root.getRight(),key);
        }
    }
    // deletion
    //Iterative Approach
    //a. insert in BST
      public void insertIterative(T key){
        if(root == null){
            root = new TreeNode<>(key);
            return;
        }
        TreeNode<T> current = root,prev=null;
        boolean duplicate = false;
        while (current != null){
            if(key.compareTo(root.getData())==0){
               duplicate = true;
               break;
            }
            if(key.compareTo(current.getData())<0){
                prev = current;
                current = current.getLeft();
            }else if(current.getData().compareTo(key)<0){
                prev = current;
                current=current.getRight();
            }
        }

        if(duplicate){
            System.out.println("Duplicate item found");
        }else {
            if(key.compareTo(prev.getData())<0){
                prev.setLeft(new TreeNode<>(key));
            }else{
                prev.setRight(new TreeNode<>(key));
            }
        }

      }
    //b. search in BST
    public TreeNode<T> searchIterative(T key){
        TreeNode<T> current  = this.root;
        while (current != null){
            if(current.getData().compareTo(key) == 0)
                return current;
            else if(key.compareTo(current.getData())<0)
                current = current.getLeft();
            else
                current = current.getRight();
        }
        return null;
    }
}
