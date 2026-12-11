package com.kodewala.Set.Set.Collection1;

import java.util.HashSet;
import java.util.Set;

public class Driver {
    public static void main(String[] args) {

        Set<String> cities = new HashSet<String>();

        cities.add("BLR");
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Hyderabad");
        cities.add("Ahmedabad");
        cities.add("Mysore");
        cities.add("Ahmedabad");

        System.out.println(cities);

        cities.remove("BLR");
        System.out.println(cities);
    }
}


/*
Set\<String> cities = new HashSet<>();
// Tomorrow, change implementation
cities = new TreeSet<>();
//This works because both `HashSet` and `TreeSet` implement the `Set` interface &#x20;

But if,
HashSet\<String> cities = new HashSet<>();
// Tomorrow, change implementation
cities = new TreeSet<>(); // Compilation error
*/