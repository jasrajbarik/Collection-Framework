package com.kodewala.Iterable.Map.Collection1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver1 {

    public static void main(String[] args) {

        // Creating a Map
        Map<String, String> map = new HashMap<>();

        // Adding key-value pairs
        map.put("KA", "Bangalore");
        map.put("WB", "Kolkata");
        map.put("TN", "Chennai");
        map.put("JH", "Ranchi");
        map.put("RJ", "Jaipur");

        System.out.println("Original Map:");
        System.out.println(map);

        // Converting Map into Set of Entries
        Set<Entry<String, String>> set = map.entrySet();

        // Creating Iterator
        Iterator<Entry<String, String>> itr = set.iterator();

        // Iterating through Map
        System.out.println("\nIterating using Iterator:");

        while (itr.hasNext()) {

            Entry<String, String> entry = itr.next();

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
