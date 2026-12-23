package com.kodewala.Map.Collection5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {

    public static void main(String[] args) {

        Map<String, Integer> productPriceMap = new HashMap<>();

        //20k products (Customers and Reseller)
        //200 Threads are reading + Trs1 is trying to update the price

        productPriceMap.put("iPhone18", 180000);
        productPriceMap.put("samsungS24", 140000);
        productPriceMap.put("onePlus19", 90000);
        productPriceMap.put("oppo", 88000);
        productPriceMap.put("iphone19", 210000);

        //reading --> (  get(productKey))  --> customer thread
        //writing --> ( put(productKey, newPrice))

       Map<String, Integer> productPriceMapSync = Collections.synchronizedMap(productPriceMap);
       productPriceMapSync.put("iPhone18",190000); //updating prince
        productPriceMapSync.get("iPhone18");

        //But the problem with synchronizedMap is that it will keep on hold the entire collections
        //It will also make the system slow.
    }
}