package com.kodewala.ArrayList.Collections2;

import java.util.ArrayList;

public class ArrayListExp1 {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();

        System.out.println("Total Elements are : "+list.size());

        list.add("Jasraj");
        list.add("Raj");
        list.add("Rahul");
        list.add("Jasraj");
        list.add("Jasraj");
        list.add("Raj");
        list.add("Rahul");
        list.add("Jasraj");
        list.add("Raj");
        list.add("Rahul");
        list.add("Jasraj");
        System.out.println(list);

        //indexing starts from 0, just like array
        System.out.println("The name is 7th position is: "+list.get(6));
        System.out.println("Total Elements are : "+list.size());

    }
}
