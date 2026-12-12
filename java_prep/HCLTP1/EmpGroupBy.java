package java_prep.HCLTP1;

import java_prep.InterviewPrepare.Employee;
import java_prep.Mphasis.Employees;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class EmpGroupBy {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(101, "Arjun", "IT", 85000.0, 28),
                new Employee(102, "Priya", "HR", 62000.0, 32),
                new Employee(103, "Vikram", "IT", 95000.0, 35),
                new Employee(104, "Ananya", "Finance", 78000.0, 29),
                new Employee(105, "Karthik", "IT", 72000.0, 25),
                new Employee(106, "Meera", "HR", 68000.0, 30),
                new Employee(107, "Rohan", "Finance", 110000.0, 41),
                new Employee(108, "Sneha", "Sales", 58000.0, 26),
                new Employee(109, "Rahul", "Sales", 82000.0, 34),
                new Employee(110, "Divya", "Finance", 78000.0, 29) // Duplicate salary/age for tie-breaker testing
        ));
//
//        Map<String,Employee> depWiseEmp=employees.stream()
//                .collect(Collectors.groupingBy(
//                        Employee::department,
//                        Collectors.collectingAndThen(
//                                Collectors.maxBy(Comparator.comparingDouble(Employee::salary)),
//                                Optional::get
//
//                        )
//
//
//                ));

//        Map<String,Long> depcountsal=employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::department,
//                                Collectors.counting()
//
//                        ));

        Map<String,List<Employee>> depcountsal = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department
                ));
        System.out.println(depcountsal);
    }
}
