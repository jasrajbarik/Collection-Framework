package com.kodewala.asList_Collections.Collection1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("Delhi");
        list.add("Bengaluru");

        List<String> list1 = Arrays.asList("BLR", "DL", "AMH");

        /*
        * asList have a fixed size
        * We cannot add new elements i.e. change the size after declaration
        * But, we can replace the elements
        * */

        list1.set(2,"West Bengal");

        System.out.println(list);
        System.out.println(list1);

        List<String> list2 = Collections.unmodifiableList(list);//Read Only
        //unmodifiableList : We cannot add, remove, set or clear.

        System.out.println(list2);

    }
}
