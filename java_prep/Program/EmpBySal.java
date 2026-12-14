package java_prep.Program;

import java_prep.InterviewPrepare.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmpBySal {
    public static void main(String[] args) {
        List<Employee> empList = Arrays.asList(new Employee(101, "Arjun Mehta", "IT", 85000.0, 29),
                new Employee(102, "Priya Nair", "HR", 62000.0, 34),
                new Employee(103, "Vikram Rao", "IT", 110000.0, 41),
                new Employee(104, "Ananya Iyer", "Finance", 78000.0, 31),
                new Employee(105, "Karthik Subramanian", "Sales", 54000.0, 26),
                new Employee(106, "Divya Krishnan", "Finance", 95000.0, 38),
                new Employee(107, "Rohan Sharma", "IT", 48000.0, 24),
                new Employee(108, "Meera Joshi", "HR", 58000.0, 28),
                new Employee(109, "Siddharth Verma", "Sales", 72000.0, 35),
                new Employee(110, "Neha Gupta", "IT", 92000.0, 33));

        List<Employee>  result=empList.stream().filter(n->n.salary() > 50000 && n.department().equals("IT"))
                .sorted(Comparator.comparingDouble(Employee::salary).reversed()).toList();

        System.out.println(result);
    }
}
