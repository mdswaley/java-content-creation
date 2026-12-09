package HashSetUniquenessAndSorted;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Q) How can we store custom objects in a HashSet while
 * maintaining both uniqueness and sorted order?
 * */
public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Raaj");
        Employee e2 = new Employee("Parth");
        Employee e3 = new Employee("Abhi");
        Employee e4 = new Employee("Bob");
        Employee e5 = new Employee("Abhi");

        Set<Employee> set = new HashSet<>();

        set.add(e1);
        set.add(e2);
        set.add(e3);
        set.add(e4);
        set.add(e5);

//        Step : 3
        TreeSet<Employee> treeSet = new TreeSet<>(set);

        System.out.println(treeSet);

    }
}

// Step : 1
class Employee implements Comparable<Employee>{
    String name;

    public Employee(String name){
        this.name = name;
    }

    @Override
    public String toString(){
        return this.name+" ";
    }

//    Step : 2
    @Override
    public int hashCode(){
        return this.name.hashCode();
    }

    @Override
    public boolean equals(Object o){
        Employee e2 = (Employee) o;
        return this.name.equals(e2.name);
    }

//  final Step
    @Override
    public int compareTo(Employee o) {
        return this.name.compareTo(o.name);
    }
}