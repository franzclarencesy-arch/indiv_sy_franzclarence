package com.joysistvi.s07.discussion;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class WhileLoopStatement {
    public static void main(String[] args) {

        // syntax

        /*
            for (initialization; condition; inc/dec) {
                statement / body of loop
            }
         */
// syntax

        /*
            while (condition) {
                statement / body of the loop
            }
            int i = 1;
            while (i <= 10){
                System.out.println("i :" + i);
                i++;
            }
         */

            Scanner scanner = new Scanner(System.in);


            int secret = 0;

            int tries = 0;

            boolean isCorrect = false;

            while  (!isCorrect) {

                System.out.println("Guess the number: ");
                int guess = scanner.nextInt();
                tries ++;

                if( guess == secret) {
                    isCorrect = true;
                } else if ( guess <= secret) {
                    System.out.println("Too Low! Try again.");
                }else  {
                    System.out.println("Too high! Try again.");
                }
            }
        System.out.println("Correct! You guessed it in " + tries + "tries.");
            scanner.close();
    }
}
