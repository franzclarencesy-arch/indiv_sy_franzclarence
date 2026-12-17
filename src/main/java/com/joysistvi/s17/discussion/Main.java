package com.joysistvi.s17.discussion;

public class Main {

        //Enum inside the class
        enum Role {
            TRAINEE,
            TRAINER,
            ADMIN
        }

    public static void main(String[] args) {
        // invoke an enum values

        //System.out.println(Day.FRIDAY);
        //AUTHENTICATION
        //AUTHORIZATION
        int role = 2;
        if (role == 1) {
            System.out.println(Role.TRAINEE);
        // TRAINEE DASHBOARD
        } else if ( role ==2){
            System.out.println(Role.ADMIN);
            // ADMIN DASHBOARD
        } else {
            System.out.println("Invalid Credential.");
        }
    }
}
