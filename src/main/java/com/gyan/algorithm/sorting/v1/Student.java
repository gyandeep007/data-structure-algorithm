package com.gyan.algorithm.sorting.v1;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Student {
    private int id;
    private String name;
    private int salary;

    public static Student of(int id,String name,int salary){
        return new Student(id,name,salary);
    }
}
