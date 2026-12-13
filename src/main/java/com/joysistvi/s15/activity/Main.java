package com.joysistvi.s15.activity;

public class Main {

    public static void main(String[] args) {

        // Create objects using Pen references
        Pen pen = new Pen("Generic", "Blue", 18.0);

        Pen ballpen = new Ballpen(
                "Pilot", "Black", 20.0, 1.0
        );

        Pen marker = new Marker(
                "Pentel", "Red", 35.0, true
        );

        Pen pencil = new Pencil(
                "Mongol", "Yellow", 10.0, "2B"
        );

        // Test the Pen object
        System.out.println("*|#################################################|*");
        System.out.println("*|                    Pen                          |*");
        System.out.println("*|#################################################|*");
        testPen(pen);

        System.out.println();

        // Test the Ballpen object
        System.out.println("*|#################################################|*");
        System.out.println("*|                   Ballpen                       |*");
        System.out.println("*|#################################################|*");
        testPen(ballpen);

        System.out.println();

        // Test the Marker object
        System.out.println("*|#################################################|*");
        System.out.println("*|                   Marker                        |*");
        System.out.println("*|#################################################|*");
        testPen(marker);

        System.out.println();

        // Test the Pencil object
        System.out.println("*|#################################################|*");
        System.out.println("*|                    Pencil                       |*");
        System.out.println("*|#################################################|*");
        testPen(pencil);

        System.out.println();

        // Demonstrate method overloading
        System.out.println("*|#################################################|*");
        System.out.println("*|                 Overloading                     |*");
        System.out.println("*|#################################################|*");

        Pen writingDemo = new Ballpen(
                "Pilot", "Black", 20.0, 1.0
        );

        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }

    // Runtime polymorphism demonstration
    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.refill();
        pen.prepareToWrite();
    }
}