package com.joysistvi.s11.activity;

public class MathMethod_Activity {
    public static void main(String[] args) {
        System.out.println("*|#################################################|*");
        System.out.println("*|           JAVA MATH METHODS ACTIVITY            |*");
        System.out.println("*|#################################################|*");

        //  Math.sqrt() - Square Display Board
        // Finds the side length of a square board using its area.
        double boardArea = 121.6;
        double boardSide = Math.sqrt(boardArea); // MATH METHOD

        System.out.println("\n SQUARE DISPLAY BOARD");
        System.out.println("Board Area: " + boardArea + " square meters"); //concatenation
        System.out.printf("Each Side: %.2f meters", boardSide); // format

        //  Math.round() - Internet Data Usage
        // Rounds the measured data usage to the nearest whole GB.
        double dataUsage = 3.7;

        System.out.println("\n\n INTERNET DATA USAGE");
        System.out.println("Measured Usage: " + dataUsage + " GB"); //concatenation
        System.out.println("Rounded Usage: " + Math.round(dataUsage) + " GB");


        System.out.println("*|#################################################|*");
        System.out.println("*               END OF MATH METHODS                |*");
        System.out.println("*|#################################################|*");





    }
}

/*
public static void main(String[] args) {












        // 5. Math.sqrt() - Square Display Board
        // Finds the side length of a square board using its area.
        double boardArea = 121;
        double boardSide = Math.sqrt(boardArea);

        System.out.println("\n5. SQUARE DISPLAY BOARD");
        System.out.println("Board Area: " + boardArea + " square meters");
        System.out.println("Each Side: " + boardSide + " meters");


        // 6. Math.round() - Internet Data Usage
        // Rounds the measured data usage to the nearest whole GB.
        double dataUsage = 3.7;

        System.out.println("\n6. INTERNET DATA USAGE");
        System.out.println("Measured Usage: " + dataUsage + " GB");
        System.out.println("Rounded Usage: " + Math.round(dataUsage) + " GB");


        System.out.println("*|#################################################|*");
        System.out.println("*               END OF MATH METHODS                |*");
        System.out.println("*|#################################################|*");
    }
}
 */