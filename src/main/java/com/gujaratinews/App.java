
package com.gujaratinews;

import java.util.Scanner;

import io.sentry.Sentry;

public class App {

    public static void main(String[] args) {

        // Initialize Sentry Error Monitoring
        Sentry.init(options -> {
            options.setDsn(System.getenv("SENTRY_DSN"));
            options.setDebug(false);
        });

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("       GUJARATI NEWS PORTAL");
            System.out.println("================================");
            System.out.println("1. Gujarat News");
            System.out.println("2. National News");
            System.out.println("3. International News");
            System.out.println("4. Sports News");
            System.out.println("5. Entertainment News");
            System.out.println("6. Search News");
            System.out.println("0. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nGujarat News:");
                    System.out.println("1. Gujarat Government Announces New Scheme");
                    System.out.println("2. Vadodara Development Project");
                    System.out.println("3. Ahmedabad Latest Updates");
                    break;

                case 2:
                    System.out.println("\nNational News:");
                    System.out.println("1. Latest Government Updates");
                    System.out.println("2. Education News");
                    System.out.println("3. Technology Updates");
                    break;

                case 3:
                    System.out.println("\nInternational News:");
                    System.out.println("1. World Latest Updates");
                    System.out.println("2. Global Technology News");
                    System.out.println("3. International Events");
                    break;

                case 4:
                    System.out.println("\nSports News:");
                    System.out.println("1. Cricket Latest Updates");
                    System.out.println("2. Football News");
                    System.out.println("3. Sports Results");
                    break;

                case 5:
                    System.out.println("\nEntertainment News:");
                    System.out.println("1. Bollywood News");
                    System.out.println("2. Movie Updates");
                    System.out.println("3. Celebrity News");
                    break;

                case 6:
                    sc.nextLine();

                    System.out.print("Enter news headline to search: ");
                    String search = sc.nextLine();

                    if (search.equalsIgnoreCase(
                            "Gujarat Government Announces New Scheme")) {
                        System.out.println("News Found!");
                    } else if (search.equalsIgnoreCase(
                            "Vadodara Development Project")) {
                        System.out.println("News Found!");
                    } else if (search.equalsIgnoreCase(
                            "Ahmedabad Latest Updates")) {
                        System.out.println("News Found!");
                    } else {
                        System.out.println("News Not Found!");
                    }
                    break;

                case 0:
                    System.out.println(
                        "Thank you for using Gujarati News Portal!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 0);

        sc.close();
        Sentry.close();
    }
}
