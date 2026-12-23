package com.kodewala.Map.Collection2;


import java.util.HashMap;
import java.util.Objects;

public class Main {

    public static void main(String[] args) {

        HashMap<Employee, String> map = new HashMap<>();

        // Creating employee
        Employee e1 = new Employee(101, "Rahul");

        // Inserting into HashMap
        map.put(e1, "Developer");

        System.out.println("Before modification:");
        System.out.println(map);

        // Retrieving and removing old entry
        String value = map.remove(e1);

        // Creating a new Employee with updated ID
        Employee e2 = new Employee(202, "Rahul");

        // Inserting new key with old value
        map.put(e2, value);

        System.out.println("\nAfter modification:");
        System.out.println(map);

        // Verifying the updated key
        System.out.println("\nRetrieving value:");
        System.out.println(map.get(e2));
    }
}
