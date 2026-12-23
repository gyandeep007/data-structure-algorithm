package com.google.datastructure.map;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MyHashmapTest {

    @Test
    void mapTest(){
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"gyandeep");
        map.put(2,"jyoti");
        map.put(3,"ram");

        for (Map.Entry<Integer,String> item  : map.entrySet()){
            System.out.println(item.getKey()+":"+map.get(item.getKey()));
        }




    }

    @Test
    void put() {
        MyHashmap map = new MyHashmap();
        map.put(1,"A");
        map.put(2,"B");
        System.out.println(map.put(1,"C"));
        System.out.println(map.get(3));
    }
}
