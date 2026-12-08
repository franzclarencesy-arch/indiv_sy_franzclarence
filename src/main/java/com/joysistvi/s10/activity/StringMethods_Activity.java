package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String message = "Exploring Web Development";

        System.out.println("Original String: " + message);

        boolean hasWeb = message.contains("Web");
        System.out.println("contains(): " + hasWeb);

        boolean hasEnding = message.endsWith("Development");
        System.out.println("endsWith(): " + hasEnding);

        boolean hasBeginning = message.startsWith("Exploring");
        System.out.println("startsWith(): " + hasBeginning);

        int position = message.indexOf("Development");
        System.out.println("indexOf(): " + position);

        String spacedText = "   Hello World!   ";
        String cleanedText = spacedText.trim();
        System.out.println("trim(): " + cleanedText);

        String updatedMessage = message.replace("Web", "App");
        System.out.println("replace(): " + updatedMessage);

        char[] letters = "FRANZ".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        double price = 499.75;
        String convertedPrice = String.valueOf(price);
        System.out.println("valueOf(): " + convertedPrice);

    }
}
