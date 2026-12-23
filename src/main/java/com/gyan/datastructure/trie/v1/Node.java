package com.gyan.datastructure.trie.v1;

public class Node {
    private String character;
    Node[] children;
    boolean leaf;
    boolean visited;

    public Node(String character){
        this.character = character;
        children = new Node[26];
    }

    public String getCharacter() {
        return character;
    }

    public void setCharacter(String character) {
        this.character = character;
    }

    public boolean isLeaf() {
        return leaf;
    }

    public void setLeaf(boolean leaf) {
        this.leaf = leaf;
    }

    public boolean isVisited() {
        return visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }
    public Node getChild(int index){
        return children[index];
    }

    @Override
    public String toString() {
        return  character;
    }
}
