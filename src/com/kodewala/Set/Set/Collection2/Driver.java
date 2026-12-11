package com.kodewala.Set.Set.Collection2;

import java.util.HashSet;
import java.util.Set;

public class Driver {
    public static void main(String[] args) {

        Set<String> cities = new HashSet<String>();

        /*  by-default size of Set is 16 and Load Factor is 0.75
        *   Threshold = 0.75 * 16 = 12
        *   When elements cross threshold the size is doubled
        *   New threshold = 0.75* (new size)
        * */

        cities.add("BLR");
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Hyderabad");
        cities.add("Ahmedabad");
        cities.add("Mysore");
        cities.add("Jamshedpur");
        cities.add("Jaipur");
        cities.add("Kolkata");
        cities.add("Shimla");
        cities.add("Vizag");
        cities.add("Pune"); //12th element

        System.out.println(cities);

        cities.add("Kashmir"); //threshold breaks

        /* New size = 32 and New threshold = 32 * 0.75 = 24
        *
        * NOTE: Whenever size changes, re-hashing occurs and the index is changed
        *      As index = spreadHash & (N-1);
        *
        *       int spreadHash = hash^(hash >>> 16);
        *       int index = spreadHash & 15; --> spreadHash & 91
        * */

        System.out.println(cities);
    }
}
