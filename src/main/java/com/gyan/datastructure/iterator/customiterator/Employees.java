package com.gyan.datastructure.iterator.customiterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Employees implements Iterable<Employee>{

    private List<Employee> employees;

    public Employees(){
        employees = new ArrayList<>();
        employees.add(new Employee(1001,"Rams","Lead", 250000L));
        employees.add(new Employee(1003,"Chinni","QA", 150000L));
        employees.add(new Employee(1002,"Posa","Dev", 150000L));
    }

    @Override
    public Iterator<Employee> iterator() {
        return employees.iterator();
    }

    public List<Employee> getEmployees(){
        return employees;
    }
}
