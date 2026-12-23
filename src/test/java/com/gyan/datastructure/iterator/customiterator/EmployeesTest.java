package com.gyan.datastructure.iterator.customiterator;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class EmployeesTest {

    @Test
    void getEmployees() {
        Employees employees = new Employees();
        List<Employee> employeeList = employees.getEmployees();
        System.out.println(employeeList);

        Collections.sort(employeeList,(e1,e2)->e2.getEmpid()-e1.getEmpid());
        System.out.println(employeeList);
    }

    @Test
    void arraySortingTest(){
        int[] arr = new int[10];
        Random random = new Random();

        for (int i = 0; i <10 ; i++) {
            arr[i] = random.nextInt(20);
        }
        ArrayUtil.printArray(arr);
        System.out.println("\nAfter sorting\n");
     int[] sorted=   Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).mapToInt(Integer::intValue).toArray();
        ArrayUtil.printArray(sorted );

    }
}
