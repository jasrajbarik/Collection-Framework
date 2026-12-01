package com.kodewala.LinkedList;

import java.util.LinkedList;

public class Driver {
    public static void main(String[] args) {

        LinkedList<String> cities = new LinkedList<String>();

        //Creating LinkedList which can store elements
        cities.add("Bangalore");
        cities.add("Chennai");
        cities.add("Hyderabad");
        cities.add("Mysore");
        cities.add("Delhi");
        cities.add("Chhattisgarh");
        cities.add("Ahmedabad");
        cities.add("Kolkata");

        cities.add("Ahmedabad");
        System.out.println(cities);

        cities.add(3,"Jamshedpur");
        System.out.println(cities);
    }
}
