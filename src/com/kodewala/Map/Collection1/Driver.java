package com.kodewala.Map.Collection1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {

    public static void main(String[] args) {

        Set<String> set = new HashSet<String>(); //using HashMap internally
        set.add("xyz");
        System.out.println(set);

        //storing Key and Value
        //key is always unique, value may be duplicate

        Map<String,String> map = new HashMap<String, String>();

        map.put("KA","BLR");
        map.put("WB","KOL");
        map.put("TN","CHN");
        map.put("AP","Amravati");
        map.put("GJ","Gandhinagar1");
        map.put("GJ","Gandhinagar2"); //as the key is duplicate, it will override the value.
        map.put("PB","CG");
        map.put("HR","CG");
        map.put("TS","HYD");
        System.out.println(map);

       // System.out.println(map.entrySet());

        System.out.println(map.get("KA"));

        for (Map.Entry<String, String> e : map.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }

    }
}
