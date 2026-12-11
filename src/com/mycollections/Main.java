/**
 *  Java program to store numbers in given order. Modify the collection.
 */

package com.mycollections;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        List<Integer> numbers = new ArrayList<>();

        // Add.
        numbers.add(4);
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(5);
        numbers.add(0);
        numbers.add(6);

        // Display.
        System.out.println(numbers); // Output: [4, 1, 2, 3, 5, 0, 6]

        // Modify.
        numbers.add(7);
        numbers.removeFirst();
        numbers.removeLast();

        // Display.
        numbers.stream().forEach(System.out::print); // Output: 123506

        // Clear.
        numbers.clear();

    }
}