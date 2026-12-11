package com.joysistvi.s13.activity;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("*|#################################################|*");
        System.out.println("*|                User Registration                |*");
        System.out.println("*|        Please enter the details below:          |*");
        System.out.println("*|#################################################|*");


        System.out.println("\n\n---------------");
        System.out.print("Enter first name: \n");
        String firstName = input.nextLine();

        System.out.println("\n\n---------------");
        System.out.print("Enter middle name: ");
        String middleName = input.nextLine();

        System.out.println("\n\n---------------");
        System.out.print("Enter last name: ");

        String lastName = input.nextLine();

        System.out.println("\n\n---------------");
        System.out.print("Enter address: ");
        String address = input.nextLine();


        System.out.println("\n\n---------------");
        System.out.print("Enter email: ");

        String email = input.nextLine();

        System.out.println("\n\n---------------");
        System.out.print("Enter password: \n\n-");
        String password = input.nextLine();

        // Create UserAccount object
        UserAccount account = new UserAccount(
                firstName,
                middleName,
                lastName,
                address,
                email,
                password
        );

        // Display account information
        System.out.println();
        System.out.println(account);

        input.close();
    }
}