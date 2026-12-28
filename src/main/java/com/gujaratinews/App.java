
package com.gujaratinews;

import java.util.Scanner;
import io.sentry.Sentry;

public class App {

    public static void main(String[] args) {

        // Initialize Sentry Error Monitoring
        Sentry.init(options -> {
            String dsn = System.getenv("SENTRY_DSN");
            options.setDsn(dsn == null ? "" : dsn);
            options.setDebug(false);
        });

        Scanner sc = new Scanner(System.in);

        // Create NewsCategory object
        NewsCategory category = new NewsCategory();

        int choice = -1;

        // All News Headlines
        String[] headlines = {
            "Gujarat Government Announces New Scheme",
            "Vadodara Development Project",
            "Ahmedabad Latest Updates",
            "Latest Government Updates",
            "Education News",
            "Technology Updates",
            "World Latest Updates",
            "Global Technology News",
            "International Events",
            "Cricket Latest Updates",
            "Football News",
            "Sports Results",
            "Bollywood News",
            "Movie Updates",
            "Celebrity News"
        };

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

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    category.showGujaratNews();
                    break;

                case 2:
                    category.showNationalNews();
                    break;

                case 3:
                    category.showInternationalNews();
                    break;

                case 4:
                    category.showSportsNews();
                    break;

                case 5:
                    category.showEntertainmentNews();
                    break;

                case 6:
                    sc.nextLine();

                    System.out.print("Enter news headline to search: ");
                    String search = sc.nextLine().trim();

                    boolean found = false;

                    for (String headline : headlines) {
                        if (!search.isEmpty() &&
                            headline.toLowerCase()
                            .contains(search.toLowerCase())) {

                            System.out.println("News Found: " + headline);
                            found = true;
                        }
                    }

                    if (!found) {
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
