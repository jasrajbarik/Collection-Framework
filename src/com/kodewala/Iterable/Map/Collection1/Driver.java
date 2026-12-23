package com.kodewala.Iterable.Map.Collection1;
/*
* We cannot directly iterate through Maps
* First we need to convert the map into set
* Then we can iterate through the converted set
*
* ListIterator --> works in both the direction, forward and backward
* ListIterator works only with Lists not Sets, As Sets are unordered, so previous() doesn't make sense
*
* */

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class Driver {
    public static void main(String[] args) {

        Map<String, String> map = new HashMap<String, String>();
        map.put("KA","Bangalore");
        map.put("WB","Kolkata");
        map.put("TN","Chennai");
        map.put("JH","Ranchi");
        map.put("RJ","Jaipur");

        //convert the map into set of Entries(Map --> Set --> apply Iterator)
        Set<Entry<String, String>> set = map.entrySet();


        Iterator<Entry<String, String>> itr = set.iterator();

        while(itr.hasNext()) {

            Entry<String, String> entry = itr.next();

            System.out.println(entry.getKey()+ " : " + entry.getValue());
        }
    }
}
