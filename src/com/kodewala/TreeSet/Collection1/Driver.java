package com.kodewala.TreeSet.Collection1;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Driver {
    public static void main(String[] args) {

        // TreeSet sort the data in alphabetical order

        Set<String> cities = new TreeSet<String>();
        cities.add("BLR");   //not duplicates are stored in Hash
        cities.add("AMH");
        cities.add("CHN");
        cities.add("KOL");
        cities.add("DEL");
        cities.add("PUN");
        cities.add("HYD");
        cities.add("XLR");
        cities.add("blr"); //compareTo method  --> int . (ASCII value)
                            /* zero --> same
                            * -ve --> first one is smaller
                            * +ve --> second one is smaller
                            */
        System.out.println(cities);

    }
}
