package com.kodewala.Iterable.Collection1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver1 {

    public static void main(String[] args) {

        Set<String> products = new HashSet<String>();
        products.add("iphone19");
        products.add("iphone20");
        products.add("iphone17");
        products.add("iphone12");
        products.add("iphone16");

        System.out.println("Using Iterator");
        Iterator<String> itr = products.iterator();

        while(itr.hasNext()) {
            String product = itr.next();
            System.out.print(product+" ");
        }
    }
}
