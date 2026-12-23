package com.gyan.datastructure.hashtable;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class HashTableTest {

    @Test
    void put() {
        HashTable table = new HashTable(5);
        table.put(1,"A");
        table.put(2,"B");
        table.put(3,"C");
        table.put(4,"D");
        table.put(5,"E");
        table.put(6,"F");
        table.put(7,"G");
        table.put(8,"H");
        System.out.println(table);
        assertEquals("F",table.get(6));
        assertEquals("A",table.get(1));
        assertEquals(true,table.containsKey(1));
        assertEquals(true,table.containsKey(5));
        assertEquals(false,table.containsKey(12));

    }

    @Test
    void testHashMap(){

        HashTable map = new HashTable();
        long start = System.currentTimeMillis();
        for (int i = 1; i <200000 ; i++) {
            map.put(i,i+"");
        }
        System.out.println("Time taken:"+(System.currentTimeMillis()-start));

    }
    @Test
    void testHashMap1(){

        HashTable map = new HashTable(200000);
        long start = System.currentTimeMillis();
        for (int i = 1; i <200000 ; i++) {
            map.put(i,i+"");
        }

        System.out.println("Time taken with initialized map:"+(System.currentTimeMillis()-start));

    }

    @Test
    void nullTest(){
        Map<String,Integer> map = new HashMap<>();
        map.put(null,1);

    }
}
