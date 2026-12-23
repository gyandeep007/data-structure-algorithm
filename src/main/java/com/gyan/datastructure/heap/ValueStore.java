package com.gyan.datastructure.heap;

public class ValueStore {
    int val1;
    int val2;
    int val3;
    String name;

    public ValueStore(String name,int val1,int val2,int val3){
        this.name = name;
        this.val1=val1;
        this.val2=val2;
        this.val3=val3;
    }
    public static ValueStore of(String name,int val1,int val2,int val3){
        return new ValueStore(name,val1,val2,val3);
    }

    @Override
    public String toString() {
        return "name:"+name+" val1 : "+val1+" val2 : "+val2+" val3 : "+val3;
    }
}
