package com.kodewala.Set.Set.Collection2;

import java.util.HashSet;
import java.util.Set;

public class Driver3  {
    public static void main(String[] args) {

        Employee1 e1 = new Employee1("Jasraj");
        Employee1 e2 = new Employee1("Jasraj");

        System.out.println(e1.equals(e2));

        Set<Employee1> set = new HashSet<Employee1>();

        set.add(e1);
        set.add(e2);
        System.out.println(set.size());

    }
}

class Employee1 {
    String name;
    public Employee1(String _name) {
        super();
        this.name = _name;
    }

    @Override
    public boolean equals(Object e2)  {
        Employee1 emp2 = (Employee1) e2;
        boolean result = emp2.name.equals(this.name);
        return result;
    }
}

