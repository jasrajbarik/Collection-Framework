package com.kodewala.Iterable.Collection1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {

    public static void main(String[] args) {

        List<String> product = new ArrayList<String>();
        product.add("iphone19");
        product.add("iphone18");
        product.add("iphone17");
        product.add("iphone15");
        product.add("iphone12");

        System.out.println(product);

        //for loop
        for(int index=0; index < product.size(); index++) {
            System.out.println(product.get(index));
        }

        //for each loop / enhanced-for loop

        for(String p : product) {
            System.out.print(p+" ");
        }

        //Using Iterator    -->  always work in forward direction
        System.out.println("\nUsing Iterator");

        Iterator<String> itr = product.iterator();
        while(itr.hasNext())   //check if next element is available or not
        {
            String p = itr.next();
            System.out.println(p);
        }
    }
}
