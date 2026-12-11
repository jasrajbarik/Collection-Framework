package com.kodewala.Set.Set.Treeify;
import java.util.HashSet;

public class Driver {
    public static void main(String[] args) {

        Customer c1 = new Customer("Jasraj", "Barik", "1@gmail.com");
        Customer c2 = new Customer("Abhishek", "Rai", "2@gmail.com");
        Customer c3 = new Customer("Shubham", "Sharma", "3@gmail.com");
        Customer c4 = new Customer("Rahul", "Kumar", "4@gmail.com");
        Customer c5 = new Customer("Amit", "Sharma", "5@gmail.com");
        Customer c6 = new Customer("Rohit", "Verma", "6@gmail.com");
        Customer c7 = new Customer("Raj", "Singh", "7@gmail.com");
        Customer c8 = new Customer("Vikas", "Patel", "8@gmail.com");
        Customer c9 = new Customer("Ankit", "Das", "9@gmail.com");

        System.out.println(c1.equals(c4));

        //store customer
        HashSet<Customer> customers = new HashSet<Customer>(64);
        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        customers.add(c4);
        customers.add(c5);
        customers.add(c6);
        customers.add(c7);
        customers.add(c8); //when the hash-collision in any particular index crosses 8, then it gets converted to tree-node
        customers.add(c9);
        System.out.println(customers.size());
    }
}
