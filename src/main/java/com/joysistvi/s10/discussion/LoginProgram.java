package com.joysistvi.s10;
import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "franzclarencesy@gmail.com";
        String registeredPassword = "franz1006";

        for (int attempts = 1; attempts <= 3; attempts++) {

            System.out.println("<<<<<LOGIN>>>>>");
            System.out.println("Enter email: ");
            String email = scanner.nextLine();
            System.out.println("Enter password");
            String password = scanner.nextLine();
            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("*|#################################################|*");
                System.out.println("======LOGIN SUCCESFUL. WELCOME CODEGO =======");
                System.out.println("*|#################################################|*");
                return;
            }else {
                System.out.println("INVALID EMAIL OR PASSWORD!  TRY AGAIN" + " " + "Attempts: " + attempts + "/3");
                if (attempts == 3) {
                    System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXX");
                    System.out.println("MAXIMUM ATTEMPTS! ERROR");
                    System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXX");
                    return;
                }
            }
        }

        scanner.close();

    }
}

/* package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "franzclarencesy@gmail.com";
        String registeredPassword = "franz1006";


        System.out.println("=== LOGIN ===");

        System.out.println("Enter email: ");
        String email = scanner.nextLine();
        System.out.println("Enter password");
        String password = scanner.nextLine();
        if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
            System.out.println("LOGIN SUCCESFUL. WELCOME CODEGO");

        }else {
            System.out.println("INVALID EMAIL OR PASSWORD");
        }
    }
}
 */

/*
 package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class StringClass {

    // RBAC -> Role Based Access Control
    // Program that identifies the access level of a role typed by the user
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter role (ADMIN/TRAINER/TRAINEE): ");
        String role = scanner.nextLine().trim();

        // toUpperCase() converts the input to ALL CAPS first

        String access;
        if (role.equalsIgnoreCase("ADMIN")) {
            access = "Full access: manage users and activity";
        } else if (role.equalsIgnoreCase("TRAINER")) {
            access = "Can record activities";
        } else if (role.equalsIgnoreCase("TRAINEE")){
            access = "Can view own submitted activity and check result";
        } else {
            access = "No access. Login first.";
        }
        System.out.println(access);


//        String access = switch (role.toUpperCase()) {
//            case "ADMIN" -> "Full access: manage users and activity";
//            case "TRAINER" -> "Can record activities";
//            case "TRAINEE" -> "Can view own submitted activity and check result";
//            default -> "No access";
//
//        };
//
//        System.out.println(access);
        scanner.close();


    }
}


 */