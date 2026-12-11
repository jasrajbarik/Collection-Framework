package com.kodewala.TreeSet.Comparable.Collection1;

import java.util.Set;
import java.util.TreeSet;

public class Driver {
    public static void main(String[] args) {

        Set<String> set = new TreeSet<String>();
        set.add("Bangalore");
        set.add("Mumbai");
        set.add("Mysore");
        set.add("Delhi");
        set.add("Dehradun");
        set.add("Ranchi");
        set.add("Kolkata");

        System.out.println(set);
        System.out.println("Mysore".compareTo("Mysore"));
    }
}
