package com.kodewala.asList_Collections.IteratorDotRemove;

import java.util.ArrayList;
import java.util.Iterator;

public class Driver {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("BLR");
        list.add("DL");
        list.add("AHM");
        list.add("JP");

        Iterator<String> iterator = list.iterator();

        while (iterator.hasNext()) {

            String value = iterator.next();

            if (value.equals("DL")) {
                iterator.remove();
            }
        }

        System.out.println(list);
    }
}