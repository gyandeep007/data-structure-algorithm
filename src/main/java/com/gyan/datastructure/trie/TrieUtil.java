package com.gyan.datastructure.trie;

public class TrieUtil {

    public static int characterToIndex(char input){
        char base_character = 'a';

        return input-base_character;
    }

    public static char indexToCharacter(int index){
        int base_index = 97;
        return  ((char)(base_index+index));
    }

    public static int getIndex(char input){
        return input-'a';
    }
    public static void main(String[] args) {
       char input='o';
      //  int index=21;

        System.out.println("Index of "+input+" :"+characterToIndex(input));
       // System.out.println("character at "+index+" :"+indexToCharacter(index));
    }
}
