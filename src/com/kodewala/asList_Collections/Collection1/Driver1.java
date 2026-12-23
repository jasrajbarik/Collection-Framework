package com.kodewala.asList_Collections.Collection1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver1 {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("Karnataka");
        list.add("Delhi");
        list.add("Jharkhand");
        list.add("Gujarat");    // modCount = 4 , expectedModCount = 4;

        /*          //try removing/add element while iteration
            //it will give ConcurrentModificationException
            --> This is called Fail Fast

            // But we can set an element: set(1,"hello") --> it doesn't increase modCount

            list.remove(2); //modCount = 5, expectedModCount = 4 --> Exception

            To overcome this situation, we have some other collections
            1. CopyOnWriteArrayList
            2. ConcurrentHashMap

            */

        Iterator<String> itr = list.iterator();
        while(itr.hasNext()) {
            String element = itr.next();
            //try removing and it will throw and Exception
            System.out.println(element);
        }
    }
}
