package com.kodewala.Iterable.Map.Collection1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Driver2 {

    public static void main(String[] args) {

        // Creating a Map
        Map<String, String> map = new HashMap<>();

        // Adding elements
        map.put("KA", "Bangalore");
        map.put("WB", "Kolkata");
        map.put("TN", "Chennai");
        map.put("JH", "Ranchi");
        map.put("RJ", "Jaipur");

        // Printing original Map
        System.out.println("Original Map:");
        System.out.println(map);

        // Iterating using Enhanced for loop
        System.out.println("\nIterating using Enhanced for loop:");

        for (Entry<String, String> entry : map.entrySet()) {

            System.out.println(
                    entry.getKey() + " : " + entry.getValue()
            );
        }
    }
}