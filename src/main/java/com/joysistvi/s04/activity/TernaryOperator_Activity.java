package com.joysistvi.s04.activity;

public class TernaryOperator_Activity {
    public static void main(String[] args) {
        int age = 18;
        boolean hasValidID = true;

        boolean isWeekend = true;
        boolean isHoliday = false;

        int score = 90;

        int num = 85;
        int num2 = 40;

        System.out.println("*|#################################################|*");
        System.out.println("*|      LOGICAL & TERNARY OPERATORS ACTIVITY       }*");
        System.out.println("*|#################################################|*");
        System.out.println("Allowed to enter event :" + ((age >= 18) && hasValidID));
        System.out.println("No classes today       :" + (isWeekend || isHoliday));
        System.out.println("Exam Result            :" + ((score >= 75) ? "Passed" : "Failed"));
        System.out.println("Larger Number          :" + ((num > num2) ? num : num2));
        System.out.println("*|#################################################|*");
    }
}
