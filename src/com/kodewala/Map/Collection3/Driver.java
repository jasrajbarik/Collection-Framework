package com.kodewala.Map.Collection3;

import java.util.TreeMap;

public class Driver {

    public static void main(String[] args) {

        TreeMap<Employee, String> employees = new TreeMap<>();

        Employee e1 = new Employee(103, "Rahul", 28);
        Employee e2 = new Employee(101, "Amit", 25);
        Employee e3 = new Employee(102, "Priya", 27);
        Employee e4 = new Employee(104, "Sneha", 30);

        employees.put(e1, "Java Developer");
        employees.put(e2, "Backend Developer");
        employees.put(e3, "Software Engineer");
        employees.put(e4, "Team Lead");

        for (Employee emp : employees.keySet()) {
            System.out.println(emp + " = " + employees.get(emp)); //toString is overridden
        }
    }
}
