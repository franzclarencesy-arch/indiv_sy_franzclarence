package com.joysistvi.s06.activity.LoadRegistrationSimulator;

import java.util.Scanner;

public class LoadRegistrationSimulator_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Dial *185# to access DITO Services");
        System.out.print("Enter USSD Code: ");
        String code = scanner.nextLine();

        if (code.equals("*185#")) {

            System.out.println("\n      === DITO LOAD & PROMOS ===      ");
            System.out.println("    [1] DITO ALL ACCESS");
            System.out.println("    [2] UNLI DATA 5G");
            System.out.println("    [3] DAILY DATA");
            System.out.println("    [4] SOCIAL & VIDEO");
            System.out.println("    [5] DATA BOOSTER");
            System.out.println("    [6] ALL-IN ONE");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();

            String promoName = "";
            String promoDetails = "";

            switch (choice) {

                case 1:
                    System.out.println("\n      === DITO ALL ACCESS ===      ");
                    System.out.println("    [1] ALL ACCESS 50");
                    System.out.println("    [2] ALL ACCESS 99");
                    System.out.println("    [3] ALL ACCESS 199");
                    System.out.print("Enter a choice: ");

                    int allAccess = scanner.nextInt();

                    switch (allAccess) {
                        case 1:
                            promoName = "DITO ALL ACCESS 50";
                            promoDetails = "2 GB Data + Unli DITO-to-DITO Calls & Texts | Validity: 3 Days";
                            break;
                        case 2:
                            promoName = "DITO ALL ACCESS 99";
                            promoDetails = "6 GB Data + Unli DITO-to-DITO Calls & Texts + 100 Mins All-Net Calls | Validity: 7 Days";
                            break;
                        case 3:
                            promoName = "DITO ALL ACCESS 199";
                            promoDetails = "15 GB Data + Unli All-Net Texts + 300 Mins All-Net Calls | Validity: 15 Days";
                            break;
                        default:
                            System.out.println(" Invalid promo choice!");
                    }
                    break;

                case 2:
                    System.out.println("\n      === UNLI DATA 5G ===      ");
                    System.out.println("    [1] UNLI 5G 40");
                    System.out.println("    [2] UNLI 5G 129");
                    System.out.println("    [3] UNLI 5G 399");
                    System.out.print("Enter a choice: ");

                    int unli5g = scanner.nextInt();

                    switch (unli5g) {
                        case 1:
                            promoName = "DITO UNLI 5G 40";
                            promoDetails = "Unlimited 5G Data | Validity: 1 Day";
                            break;
                        case 2:
                            promoName = "DITO UNLI 5G 129";
                            promoDetails = "Unlimited 5G Data | Validity: 3 Days";
                            break;
                        case 3:
                            promoName = "DITO UNLI 5G 399";
                            promoDetails = "Unlimited 5G Data | Validity: 30 Days";
                            break;
                        default:
                            System.out.println(" Invalid promo choice!");
                    }
                    break;

                case 3:
                    System.out.println("\n      === DAILY DATA ===      ");
                    System.out.println("    [1] DAILY 10");
                    System.out.println("    [2] DAILY 30");
                    System.out.println("    [3] DAILY 50");
                    System.out.print("Enter a choice: ");

                    int daily = scanner.nextInt();

                    switch (daily) {
                        case 1:
                            promoName = "DITO DAILY 10";
                            promoDetails = "500 MB Data daily + Unli DITO Texts | Validity: 1 Day";
                            break;
                        case 2:
                            promoName = "DITO DAILY 30";
                            promoDetails = "1 GB Data daily | Validity: 3 Days";
                            break;
                        case 3:
                            promoName = "DITO DAILY 50";
                            promoDetails = "1 GB Data daily | Validity: 7 Days";
                            break;
                        default:
                            System.out.println(" Invalid promo choice!");
                    }
                    break;

                case 4:
                    System.out.println("\n      === SOCIAL & VIDEO ===      ");
                    System.out.println("    [1] SOCIAL BUNDLE 25");
                    System.out.println("    [2] VIDEO & STREAM 99");
                    System.out.println("    [3] APPS ALL ACCESS 149");
                    System.out.print("Enter a choice: ");

                    int social = scanner.nextInt();

                    switch (social) {
                        case 1:
                            promoName = "DITO SOCIAL BUNDLE 25";
                            promoDetails = "Unli Facebook, Messenger, Instagram, TikTok | Validity: 2 Days";
                            break;
                        case 2:
                            promoName = "DITO VIDEO & STREAM 99";
                            promoDetails = "5 GB for YouTube, Netflix, TikTok + 2 GB Open Data | Validity: 7 Days";
                            break;
                        case 3:
                            promoName = "DITO APPS ALL ACCESS 149";
                            promoDetails = "10 GB for top apps + 3 GB Open Data | Validity: 15 Days";
                            break;
                        default:
                            System.out.println(" Invalid promo choice!");
                    }
                    break;

                case 5:
                    System.out.println("\n      === DATA BOOSTER ===      ");
                    System.out.println("    [1] BOOST 1GB 20");
                    System.out.println("    [2] BOOST 3GB 50");
                    System.out.println("    [3] BOOST 10GB 150");
                    System.out.print("Enter a choice: ");

                    int booster = scanner.nextInt();

                    switch (booster) {
                        case 1:
                            promoName = "DITO DATA BOOSTER 1GB";
                            promoDetails = "1 GB additional data (no expiry)";
                            break;
                        case 2:
                            promoName = "DITO DATA BOOSTER 3GB";
                            promoDetails = "3 GB additional data (no expiry)";
                            break;
                        case 3:
                            promoName = "DITO DATA BOOSTER 10GB";
                            promoDetails = "10 GB additional data (no expiry)";
                            break;
                        default:
                            System.out.println(" Invalid promo choice!");
                    }
                    break;

                case 6:
                    System.out.println("\n      === ALL-IN ONE ===      ");
                    System.out.println("    [1] ALL-IN ONE 55");
                    System.out.println("    [2] ALL-IN ONE 110");
                    System.out.println("    [3] ALL-IN ONE 250");
                    System.out.print("Enter a choice: ");

                    int allin = scanner.nextInt();

                    switch (allin) {
                        case 1:
                            promoName = "DITO ALL-IN ONE 55";
                            promoDetails = "2 GB Data + Unli DITO Calls & Texts + 50 Mins All-Net | Validity: 3 Days";
                            break;
                        case 2:
                            promoName = "DITO ALL-IN ONE 110";
                            promoDetails = "6 GB Data + Unli DITO Calls & Texts + 150 Mins All-Net | Validity: 7 Days";
                            break;
                        case 3:
                            promoName = "DITO ALL-IN ONE 250";
                            promoDetails = "18 GB Data + Unli All-Net Texts + 500 Mins All-Net Calls | Validity: 30 Days";
                            break;
                        default:
                            System.out.println(" Invalid promo choice!");
                    }
                    break;

                default:
                    System.out.println(" Invalid main menu choice!");
            }

            if (!promoName.equals("")) {

                System.out.println("\n=====================================");
                System.out.println("      " + promoName);
                System.out.println("     " + promoDetails);
                System.out.println("=====================================");
                System.out.println("    [1] Subscribe Now");
                System.out.println("    [2] Exit");
                System.out.print("Enter a choice: ");

                int action = scanner.nextInt();

                if (action == 1) {
                    System.out.println("\n SUCCESS! You are now subscribed to: " + promoName);
                    System.out.println(" You will receive a confirmation message shortly. Thank you!");
                }
                else if (action == 2) {
                    System.out.println(" Thank you for using DITO Services! Have a great day!");
                }
                else {
                    System.out.println(" Invalid choice! Exiting...");
                }
            }

        }
        else {
            System.out.println(" Invalid USSD Code! Please dial *185#.");
        }

        scanner.close();
    }
}