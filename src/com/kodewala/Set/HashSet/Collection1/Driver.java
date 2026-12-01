package com.kodewala.Set.HashSet.Collection1;

import java.util.HashSet;

public class Driver {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<String>();
        set.add("BLR");
        set.add("DL");
        set.add("CH");
        set.add("AHM");
        set.add("CH");
        set.add("BLR");

        System.out.println(set);
    }
}
