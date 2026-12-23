package com.google.datastructure.map;

import org.junit.jupiter.api.Test;

import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

class EntryTest {

    @Test
    void setKey() {
        LinkedList<Entry> entries = new LinkedList<>();
        entries.add(new Entry(1,"A"));
        entries.add(new Entry(2,"B"));
        entries.add(new Entry(3,"C"));
        System.out.println(entries);
         for (Entry entry:entries){
             if(entry.getKey()==2)
                 entries.remove(entry);
         }
        System.out.println(entries);

    }
}
