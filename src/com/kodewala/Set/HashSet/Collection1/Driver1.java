package com.kodewala.Set.HashSet.Collection1;

class Person {

}


public class Driver1 {
    public static void main(String[] args) {

        String city1 = "Chennai"; //-1887669656 --> apply some formula --> 9th index.
        String city2= "CheNNai";
        String city3 = "Chennai";

        int hash1 = city1.hashCode();
        int hash2 = city2.hashCode();
        int hash3 = city3.hashCode();

        System.out.println(hash1);
        System.out.println(hash2);
        System.out.println(hash3);

        Person p1 = new Person();
        Person p2 = new Person();

        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());

    }
}