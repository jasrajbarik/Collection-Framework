package com.kodewala.Set.Set.Collection2;

import java.util.HashSet;
import java.util.Set;

public class Driver2 {
    public static void main(String[] args) {

        Employee e1 = new Employee("Jasraj");
        Employee e2 = new Employee("Jasraj");

        System.out.println(e1.equals(e2));

        Set<Employee> set = new HashSet<Employee>();

        set.add(e1);
        set.add(e2);
        System.out.println(set.size());

    }
}

class Employee {
    String name;
    public Employee(String _name) {
        super();
        this.name = _name;
    }
}
