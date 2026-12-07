package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("How many students? ");
        int studentCount = scanner.nextInt();

        System.out.print("How many subjects? ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine();

        String[] subjectList = new String[subjectCount];
        String[] studentList = new String[studentCount];
        double[][] studentGrades = new double[studentCount][subjectCount];

        System.out.println("\nEnter the subjects:");

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            subjectList[i] = scanner.nextLine();
        }

        System.out.println("\nStudent Information");

        for (int i = 0; i < studentCount; i++) {

            System.out.print("\nStudent name: ");
            studentList[i] = scanner.nextLine();

            System.out.println("Enter grades:");

            for (int j = 0; j < subjectCount; j++) {
                System.out.print(subjectList[j] + " grade: ");
                studentGrades[i][j] = scanner.nextDouble();
            }

            scanner.nextLine();
        }

        System.out.println("\n========== GRADES REPORT ==========");

        System.out.printf("%-15s", "Student");

        for (int i = 0; i < subjectCount; i++) {
            System.out.printf("%-15s", subjectList[i]);
        }

        System.out.printf("%-10s%n", "Average");

        for (int i = 0; i < studentCount; i++) {

            double sumOfGrades = 0;

            System.out.printf("%-15s", studentList[i]);

            for (int j = 0; j < subjectCount; j++) {

                double grade = studentGrades[i][j];

                System.out.printf("%-15.2f", grade);

                sumOfGrades += grade;
            }

            double studentAverage = sumOfGrades / subjectCount;

            System.out.printf("%-10.2f%n", studentAverage);
        }

        System.out.println("===================================");

        scanner.close();
    }
}