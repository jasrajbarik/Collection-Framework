package com.kodewala.ArrayList.Collections3;

import java.util.ArrayList;

public class ArrayListExp2 {

    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<String>();

        cities.add("Bangalore");
        cities.add("Delhi");
        cities.add("Kolkata");
        cities.add("Chennai");
        cities.add("Mumbai");
        cities.add("Hyderabad");
        cities.add("Jaipur");
        cities.add("Ahmedabad");
        System.out.println(cities);

        cities.remove(3);
        System.out.println(cities);

        cities.add(3,"Kochi");
        System.out.println(cities);
    }
}
