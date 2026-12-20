package org.example;

import org.example.dto.Employee;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class WordFreqDepWiseAvgSal {
    public static void main(String[] args) {
        String str = "Test my logic i am still legend";

        Map<String, Long> strFreq = Stream.of(str.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Frequency of str " + strFreq);

        Employee employee1 = new Employee(101, "Ram", 10000.00, "HR");
        Employee employee2 = new Employee(101, "Sam", 12000.00, "IT");
        Employee employee3 = new Employee(103, "Zam", 10000.00, "IT");
        Employee employee4 = new Employee(102, "Jam", 3000.00, "HR");
        Employee employee5 = new Employee(102, "Tam", 15000.00, "IT");
        List<Employee> empList = List.of(employee1, employee2, employee3, employee4, employee5);

        Map<String, Double> empSort = empList.stream().collect(Collectors.groupingBy(Employee::Department, Collectors.averagingDouble(Employee::salary)));
        System.out.println(empSort);
    }
}
