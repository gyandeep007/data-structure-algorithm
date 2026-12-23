package com.gyan.algorithm.sorting.v1;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void sortingTest(){
        Student s1 = Student.of(1,"A",1500);
        Student s2 = Student.of(2,"B",1700);
        Student s3 = Student.of(3,"B",2700);
        List<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        System.out.println(students);
        Collections.sort(students,(s11,s21)-> s21.getId()-s11.getId());
        System.out.println(students);
    }

    @Test
    void sortingT1(){
        Comparator<Integer> comparator = (Integer o1,Integer o2)->{
            if(o2<o1)
                return -1;
            else if(o1 == o2)
                return 0;
            else
                return 1;
        };

        TreeSet<Integer> tree = new TreeSet<>(comparator);
        tree.add(45);
        tree.add(12);
        tree.add(6);
        tree.add(1);
        tree.add(100);
        System.out.println(tree);
    }
}
