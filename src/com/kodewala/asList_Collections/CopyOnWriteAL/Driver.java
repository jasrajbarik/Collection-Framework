package com.kodewala.asList_Collections.CopyOnWriteAL;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver {
    public static void main(String[] args) {

        //ConcurrentHashMap and CopyOnWriteArrayList are Fail Safe
        //Fail Safe: We can add and remove elements while iteration

        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("BLR");
        list.add("DL") ;
        list.add("KOL");
        list.add("JP");
        list.add("AMH");

        Iterator<String> itr = list.iterator();
        while(itr.hasNext()) {
            String element = itr.next();
            System.out.println(element);
            list.add("Mumbai");

        }
        System.out.println(list);
    }
}
