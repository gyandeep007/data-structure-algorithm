package com.gyan.datastructure.iterator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class IteratorExample {

    public static void main(String[] args) {
        List<String> names  = new ArrayList<>();
        names.add("Rams");
        names.add("Posa");
        names.add("Chinni");
        System.out.println("Before processing"+names);
        processNames(names);
        System.out.println("After processing"+names);

    }

    public static void processNames(List<String> names){
        Iterator<String> itr = names.iterator();
        while (itr.hasNext()) {
            String name = itr.next();
            System.out.println(itr.toString());
            if(name.equals("Rams"))
                itr.remove();
        }
    }
}
