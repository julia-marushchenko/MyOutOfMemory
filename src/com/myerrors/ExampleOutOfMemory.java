/**
 * Java program to demonstrate OutOfMemory Error when object in Heap are getting new values constantly.
 */

package com.myerrors;

import java.util.ArrayList;
import java.util.Random;

/**
 * ExampleOutOfMemory class.
 */
public class ExampleOutOfMemory {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating ArrayList object.
        ArrayList<Integer> myList = new ArrayList<>();

        // Adding random elements to myList.
        Random random = new Random();
        while (true) {
            myList.add(random.nextInt()); // Output: java.lang.OutOfMemoryError: Java heap space
        }
    }
}