package org.example;

import org.example.dto.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class FindDoublicatesAndSecondHighest {
    public static void main(String[] args) {
        Employee employee1 = new Employee(101, "Ram", 10000.00);
        Employee employee2 = new Employee(101, "Sam", 12000.00);
        Employee employee3 = new Employee(103, "Zam", 10000.00);
        Employee employee4 = new Employee(102, "Jam", 3000.00);
        Employee employee5 = new Employee(102, "Tam", 15000.00);
        List<Employee> empList = List.of(employee1, employee2, employee3, employee4, employee5);
        Set<Employee> filteredEmp = new HashSet<>();
     empList.stream().filter(e -> !filteredEmp.add(e)).forEach(System.out::println);
       // System.out.println("duplicates " + duplicatesEmpList);
        System.out.print("Second highest emp by salary ");
        filteredEmp.stream().sorted(Comparator.comparing(Employee::salary).reversed()).limit(1).forEach(System.out::print);

    }
}
