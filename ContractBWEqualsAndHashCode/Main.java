package ContractBWEqualsAndHashCode;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Raaj");
        Employee emp2 = new Employee("Raaj");

        HashSet<Employee> employees = new HashSet<>();

        employees.add(emp1);
        employees.add(emp2);

        System.out.println(emp1.equals(emp2));

        System.out.println(emp1.hashCode());
        System.out.println(emp2.hashCode());

        System.out.println(employees.size());
    }
}

class Employee{
    String name;

    public Employee(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object emp2){
        Employee e2 = (Employee) emp2;
        boolean res = this.name.equals(e2.name);

        return res;
    }

//    @Override
//    public int hashCode(){
//        return 100;
//    }

}
