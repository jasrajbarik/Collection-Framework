package com.kodewala.AfterProject.Collection1;

import java.util.ArrayList;
import java.util.List;

public class Driver {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        //storing
        list.add("Bangalore");
        list.add("Mumbai");
        list.add("Delhi");
        list.add("Mysore");
        list.add("Chennai");
        list.add("Kolkata");
        list.add("mathura");

        //processing --> biz logic
        for(String city : list) {
            if (city.toLowerCase().startsWith("m")) {
                System.out.println(city);
            }
        }
    }
}
