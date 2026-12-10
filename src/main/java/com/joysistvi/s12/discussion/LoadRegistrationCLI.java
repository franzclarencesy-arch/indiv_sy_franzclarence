
package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);
    static boolean running = true;

    public static void main(String[] args) {
        dialUssdCode();
    }

    // USSD Code
    public static void dialUssdCode() {

        System.out.println("Dial *185# to access DITO Services");
        System.out.print("Enter USSD Code: ");

        String code = scanner.nextLine().trim();

        if (code.equals("*185#")) {
            promptMainMenu();
        } else {
            System.out.println("Invalid USSD Code! Please dial *185#.");
        }
    }

    // Main Menu
    public static void promptMainMenu() {

        while (running) {

            clearScreen();

            System.out.println("\n      === DITO LOAD & PROMOS ===");
            System.out.println("    [1] DITO ALL ACCESS");
            System.out.println("    [2] UNLI DATA 5G");
            System.out.println("    [3] DAILY DATA");
            System.out.println("    [4] SOCIAL & VIDEO");
            System.out.println("    [5] DATA BOOSTER");
            System.out.println("    [6] ALL-IN ONE");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    goPlusPromo();
                    break;

                case 2:
                    unli5GPromo();
                    break;

                case 3:
                    goPromo();
                    break;

                case 4:
                    goExtraPromo();
                    break;

                case 5:
                    dataBoosterPromo();
                    break;

                case 6:
                    allInOnePromo();
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
                    break;
            }
        }

        scanner.close();
    }

    // DITO ALL ACCESS
    public static void goPlusPromo() {

        while (running) {

            clearScreen();

            System.out.println("\n      === DITO ALL ACCESS ===");
            System.out.println("    [1] ALL ACCESS 50");
            System.out.println("    [2] ALL ACCESS 99");
            System.out.println("    [3] ALL ACCESS 199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("DITO ALL ACCESS 50",
                            "2 GB Data + Unli DITO-to-DITO Calls & Texts | Validity: 3 Days");
                    return;

                case 2:
                    promoDetailsMenu("DITO ALL ACCESS 99",
                            "6 GB Data + Unli DITO-to-DITO Calls & Texts + 100 Mins All-Net Calls | Validity: 7 Days");
                    return;

                case 3:
                    promoDetailsMenu("DITO ALL ACCESS 199",
                            "15 GB Data + Unli All-Net Texts + 300 Mins All-Net Calls | Validity: 15 Days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice! Please try again.");
                    break;
            }
        }
    }

    // UNLI DATA 5G
    public static void unli5GPromo() {

        while (running) {

            clearScreen();

            System.out.println("\n      === UNLI DATA 5G ===");
            System.out.println("    [1] UNLI 5G 40");
            System.out.println("    [2] UNLI 5G 129");
            System.out.println("    [3] UNLI 5G 399");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("DITO UNLI 5G 40",
                            "Unlimited 5G Data | Validity: 1 Day");
                    return;

                case 2:
                    promoDetailsMenu("DITO UNLI 5G 129",
                            "Unlimited 5G Data | Validity: 3 Days");
                    return;

                case 3:
                    promoDetailsMenu("DITO UNLI 5G 399",
                            "Unlimited 5G Data | Validity: 30 Days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice! Please try again.");
                    break;
            }
        }
    }

    // DAILY DATA
    public static void goPromo() {

        while (running) {

            clearScreen();

            System.out.println("\n      === DAILY DATA ===");
            System.out.println("    [1] DAILY 10");
            System.out.println("    [2] DAILY 30");
            System.out.println("    [3] DAILY 50");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("DITO DAILY 10",
                            "500 MB Data daily + Unli DITO Texts | Validity: 1 Day");
                    return;

                case 2:
                    promoDetailsMenu("DITO DAILY 30",
                            "1 GB Data daily | Validity: 3 Days");
                    return;

                case 3:
                    promoDetailsMenu("DITO DAILY 50",
                            "1 GB Data daily | Validity: 7 Days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice! Please try again.");
                    break;
            }
        }
    }

    // SOCIAL & VIDEO
    public static void goExtraPromo() {

        while (running) {

            clearScreen();

            System.out.println("\n      === SOCIAL & VIDEO ===");
            System.out.println("    [1] SOCIAL BUNDLE 25");
            System.out.println("    [2] VIDEO & STREAM 99");
            System.out.println("    [3] APPS ALL ACCESS 149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("DITO SOCIAL BUNDLE 25",
                            "Unli Facebook, Messenger, Instagram, TikTok | Validity: 2 Days");
                    return;

                case 2:
                    promoDetailsMenu("DITO VIDEO & STREAM 99",
                            "5 GB for YouTube, Netflix, TikTok + 2 GB Open Data | Validity: 7 Days");
                    return;

                case 3:
                    promoDetailsMenu("DITO APPS ALL ACCESS 149",
                            "10 GB for top apps + 3 GB Open Data | Validity: 15 Days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice! Please try again.");
                    break;
            }
        }
    }

    // DATA BOOSTER
    public static void dataBoosterPromo() {

        while (running) {

            clearScreen();

            System.out.println("\n      === DATA BOOSTER ===");
            System.out.println("    [1] BOOST 1GB 20");
            System.out.println("    [2] BOOST 3GB 50");
            System.out.println("    [3] BOOST 10GB 150");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("DITO DATA BOOSTER 1GB",
                            "1 GB additional data (no expiry)");
                    return;

                case 2:
                    promoDetailsMenu("DITO DATA BOOSTER 3GB",
                            "3 GB additional data (no expiry)");
                    return;

                case 3:
                    promoDetailsMenu("DITO DATA BOOSTER 10GB",
                            "10 GB additional data (no expiry)");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice! Please try again.");
                    break;
            }
        }
    }

    // ALL-IN ONE
    public static void allInOnePromo() {

        while (running) {

            clearScreen();

            System.out.println("\n      === ALL-IN ONE ===");
            System.out.println("    [1] ALL-IN ONE 55");
            System.out.println("    [2] ALL-IN ONE 110");
            System.out.println("    [3] ALL-IN ONE 250");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("DITO ALL-IN ONE 55",
                            "2 GB Data + Unli DITO Calls & Texts + 50 Mins All-Net | Validity: 3 Days");
                    return;

                case 2:
                    promoDetailsMenu("DITO ALL-IN ONE 110",
                            "6 GB Data + Unli DITO Calls & Texts + 150 Mins All-Net | Validity: 7 Days");
                    return;

                case 3:
                    promoDetailsMenu("DITO ALL-IN ONE 250",
                            "18 GB Data + Unli All-Net Texts + 500 Mins All-Net Calls | Validity: 30 Days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice! Please try again.");
                    break;
            }
        }
    }

    // Promo Details and Subscribe/Exit
    public static void promoDetailsMenu(String promoName,
                                        String promoDetails) {

        while (running) {

            clearScreen();

            System.out.println("\n=====================================");
            System.out.println("      " + promoName);
            System.out.println("     " + promoDetails);
            System.out.println("=====================================");

            System.out.println("    [1] Subscribe Now");
            System.out.println("    [2] Exit");

            int action = getInput("Enter a choice: ");

            switch (action) {

                case 1:
                    System.out.println("\nSUCCESS! You are now subscribed to: "
                            + promoName);
                    System.out.println("You will receive a confirmation message shortly. Thank you!");
                    running = false;
                    return;

                case 2:
                    System.out.println("Thank you for using DITO Services! Have a great day!");
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
                    break;
            }
        }
    }

    // Numeric Input Helper
    public static int getInput(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Clear Terminal
    public static void clearScreen() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
