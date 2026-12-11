package com.kodewala.TreeSet.Collection2;

import java.util.Set;
import java.util.TreeSet;

public class Driver {
    public static void main(String[] args) {

        Product p1 = new Product("iphone18","electronic");
        Product p2 = new Product("iphone18","electronic");
        Product p3 = new Product("iphone18","mobile");
        Product p4 = new Product("samsung24","electronic");
        Product p5 = new Product("lg22","electronic");
        Product p6 = new Product("a_huawei22","electronic");
        Product p7 = new Product("z_huawei22","electronic");

        Set<Product>  products = new TreeSet<Product>();
        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);
        products.add(p6);
        products.add(p7);

        System.out.println(products);

        for(Product p : products) {
            System.out.println(p.item + " " + p.type);
        }
    }
}
