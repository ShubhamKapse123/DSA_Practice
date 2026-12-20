package org.example;

import org.example.dto.Employee;

import java.util.*;


public class FindDoublicatesAndSecondHighest {
    public static void main(String[] args) {
        Employee employee1 = new Employee(101, "Ram", 10000.00,"HR");
        Employee employee2 = new Employee(101, "Sam", 12000.00,"IT");
        Employee employee3 = new Employee(103, "Zam", 10000.00,"IT");
        Employee employee4 = new Employee(102, "Jam", 3000.00,"HR");
        Employee employee5 = new Employee(102, "Tam", 15000.00,"IT");
        List<Employee> empList = List.of(employee1, employee2, employee3, employee4, employee5);
        Set<Integer> filteredEmp = new HashSet<>();
        System.out.println("duplicates employee");
        empList.stream().
                filter(e -> !filteredEmp.add(e.empId()))
                .forEach(System.out::println);
        System.out.println("Second highest emp by salary ");
        empList.stream().map(Employee::salary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .ifPresent(System.out::println);
    }
}
