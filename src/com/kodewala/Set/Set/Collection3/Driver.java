package com.kodewala.Set.Set.Collection3;

import java.util.HashSet;

public class Driver {
    public static void main(String[] args) {

        String name1 = "Jasraj";
        String name2 = "Jasraj";
        System.out.println(name1.equals(name2));

        Customer c1 = new Customer("Jasraj", "Barik", "jasraj@kw.com");
        Customer c2 = new Customer("Abhishek", "Raj", "raj@kw.com");
        Customer c3 = new Customer("Shubham", "Sharma", "shubham@kw.com");
        Customer c4 = new Customer("Jasraj", "Barik", "jasraj@kw.com");

        System.out.println(c1.equals(c4));

        //store customer
        HashSet<Customer> customers = new HashSet<Customer>();
        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        customers.add(c4);
        System.out.println(customers.size());
        System.out.println(c1);

/*        for (Customer customer : customers) {
            System.out.println(customer);
        }*/
    }
}
