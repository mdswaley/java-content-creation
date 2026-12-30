package StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Find all employees who belong to the IT department.
 * */
public class Main3 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Rahul", "IT"),
                new Employee(2, "Priya", "HR"),
                new Employee(3, "Amit", "Finance"),
                new Employee(4, "Sneha", "IT"),
                new Employee(5, "Vikash", "Sales"),
                new Employee(6, "Neha", "IT"),
                new Employee(7, "Rohit", "Finance"),
                new Employee(8, "Pooja", "IT"),
                new Employee(9, "Karan", "Sales"),
                new Employee(10, "Anjali", "HR")
        );


        employees.parallelStream()
                .filter(emp -> emp.getDepartment().equals("IT"))
                .forEach(p -> System.out.println(p.getName()+" executing : "+Thread.currentThread().getName()));




    }
}

class Employee {
    private int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }
}
