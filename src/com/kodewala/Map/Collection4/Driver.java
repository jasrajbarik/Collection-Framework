package com.kodewala.Map.Collection4;



import java.util.Map.Entry;
import java.util.TreeMap;

class Employee implements Comparable<Employee> {

    String empId;

    public Employee(String empId) {
        this.empId = empId;
    }

    @Override
    public int compareTo(Employee o) {
        return this.empId.compareTo(o.empId);
    }

    @Override
    public String toString() {
        return empId;
    }
}

class Name {

    String name;

    public Name(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class Driver {

    public static void main(String[] args) {

        TreeMap<Employee, Name> map = new TreeMap<>();

        map.put(new Employee("EMP501"), new Name("Arjun"));
        map.put(new Employee("EMP203"), new Name("Neha"));
        map.put(new Employee("EMP708"), new Name("Vikram"));
        map.put(new Employee("EMP102"), new Name("Priya"));
        map.put(new Employee("EMP405"), new Name("Rahul"));
        map.put(new Employee("EMP501"), new Name("Arjun"));
        map.put(new Employee("emp501"), new Name("Arjun"));

        System.out.println("Printing Map:");
        System.out.println(map);

        System.out.println("\nPrinting Entry Set:");
        System.out.println(map.entrySet());

        System.out.println("\nPrinting Keys:");
        System.out.println(map.keySet());

        System.out.println("\nPrinting Values:");
        System.out.println(map.values());

        System.out.println("\nIterating through Entry Set:");

        for (Entry<Employee, Name> e : map.entrySet()) {
            System.out.println(
                    e.getKey().empId + " = " + e.getValue().name
            );
        }
    }
}


