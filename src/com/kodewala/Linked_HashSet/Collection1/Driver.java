package com.kodewala.Linked_HashSet.Collection1;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {

    public static void main(String[] args) {

        //Linked HashSet store the data in order

        Set<String> cities = new LinkedHashSet<String>();
        cities.add("BLR");
        cities.add("AMH");
        cities.add("CHN");
        cities.add("KOL");
        cities.add("DEL");
        cities.add("PUN");
        cities.add("HYD");
        cities.add("BLR");

        System.out.println(cities);

    }
}
