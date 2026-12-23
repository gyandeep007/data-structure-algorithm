package com.neetcode;



public class BiggestXOR {

    public int solve(int[] arr){
        if(arr.length==1){
            return arr[0]^arr[0];
        }
        Trie trie = new Trie();
        trie.insert(arr[0]);
        int maxXOR = Integer.MIN_VALUE;
        for (int i=1;i<arr.length;i++){
            maxXOR = Math.max(maxXOR,xor(arr[i],trie));
            trie.insert(arr[i]);

        }
        return maxXOR;
    }



    public int xor(int value,Trie trie){
        Node current = trie.getRoot();
        int num=0;
        for (int i=5;i>=0;i--){
            int bit = (value>>i)&1;
            if(current.hasChild(1-bit)){
                int temp = (1-bit)^bit;
                num+=Math.pow(2,i)*temp;
                current=current.getChild(1-bit);
            }else{
               int temp = bit^bit;
                num+=Math.pow(2,i)*(temp);
                current=current.getChild(bit);
            }
        }
        return num;
    }

    public static class Trie{
        Node root;
        public Trie(){
            root = new Node();
        }

        public boolean hasChild(int child){
            return root.hasChild(child);
        }

        public void addChild(int child){
            root.addChild(child);
        }

        public Node getChild(int node){
            return root.getChild(node);
        }

        public Node getRoot() {
            return root;
        }



        public void insert(int num){
            Node current = root;
            for (int i=5;i>=0;i--){
                int bit = (num>>i)&1;
                if(!current.hasChild(bit)){
                    current.addChild(bit);
                }
                current=current.getChild(bit);
            }
        }
    }


    public static class Node{
        Node left;
        Node right;

        public Node(){
        }

        public boolean hasChild(int child){
            return child==1?right!=null: left!=null;
        }
        public void addChild(int child){
           if(child == 1){
               right = new Node();
           }else{
               left = new Node();
           }
        }
        public Node getChild(int node){
            return node == 1?right:left;
        }
    }

    public int solve(String input){
        int num = 0;
        int len = input.length()-1;
        for (int i=0;i<input.length();i++){
            num+=Integer.parseInt(Character.toString(input.charAt(i)))*(1<<len);
            len--;
        }
        return num;
    }
}
