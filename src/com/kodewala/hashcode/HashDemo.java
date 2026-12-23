package com.kodewala.hashcode;


public class HashDemo {

    public static void main(String[] args) {

        String key = "Apple";

        // Original hashCode
        int h = key.hashCode();

        // Spread hash
        int spreadHash = h ^ (h >>> 16);

        // HashMap capacity
        int N = 16;

        // Bucket index
        int index = spreadHash & (N - 1);

        System.out.println("Original Hash: " + h);
        System.out.println("Spread Hash: " + spreadHash);
        System.out.println("Capacity: " + N);
        System.out.println("Bucket Index: " + index);
    }
}

