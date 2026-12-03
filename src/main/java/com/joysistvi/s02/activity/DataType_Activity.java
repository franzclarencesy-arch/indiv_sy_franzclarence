package com.joysistvi.s02.activity;

public class DataType_Activity {
    public static void main(String[] args) {
        String studentName = "Franz Clarence Sy";
        char section =  'B';
        byte Age = 23;
        short yearLevel = 3;
        int enrollmentCount = 3000;
        long studentCount = 8000000000l;
        float studentTemperature = 35.5F;
        double pi  = 3.14926359;
        boolean isJavaFun = true;

        // Display Output
        System.out.println("*|#################################################|*");
        System.out.println("*|         *||JAVA DATA TYPES ACTIVITY||*          |*");
        System.out.println("*|#################################################|*");

        System.out.println("Student Name (String)   : " + studentName);
        System.out.println("Section (char)          : " + section);
        System.out.println("Student Age (byte)      : " + Age);
        System.out.println("Year Level (short)      : " + yearLevel);
        System.out.println("Enrollment Count (int)  : " + enrollmentCount);
        System.out.println("Student Count (long) : " +  studentCount);
        System.out.println("Body Temperature (float): " + studentTemperature + " °C");
        System.out.println("Approx Pi (double)      : " + pi);
        System.out.println("Is Java Fun? (boolean)  : " + isJavaFun);

        System.out.println("*|#################################################|*");

    }
}
