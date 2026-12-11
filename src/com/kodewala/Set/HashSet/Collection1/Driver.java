package com.kodewala.Set.HashSet.Collection1;

import java.util.HashSet;

public class Driver {
    public static void main(String[] args) {

        //default capacity : 16 (index 0 to 15)
        String element = "BLR";
        int hash = element.hashCode();
        System.out.println(hash);

        //bitwise AND operator : hash & (N-1) --->

        int spreadHash = hash^(hash >>> 16);
        int index = spreadHash & 15;
        System.out.println(index);

        HashSet<String> set = new HashSet<String>(16);
        set.add("BLR");
        set.add("DL");
        set.add("CH");
        set.add("AHM");
        set.add("CH");
        set.add("BLR");

        System.out.println(set);
    }
}
