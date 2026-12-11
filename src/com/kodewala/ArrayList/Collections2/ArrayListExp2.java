package com.kodewala.ArrayList.Collections2;

import java.util.ArrayList;

public class ArrayListExp2 {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        int totalElement = Integer.parseInt(args[0]);

        for(int i =0; i < totalElement; i++) {
            list.add("some_element_"+i);
        }

        list.add("Jasraj"); //adding this later i.e. after passing program arguments(CLA)
        System.out.println(list);
        System.out.println("Total Elements are : "+list.size());
    }
}
