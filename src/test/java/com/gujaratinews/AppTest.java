package com.gujaratinews;

import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.Test;

public class AppTest {

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(original);
        }

        return output.toString();
    }

    @Test
    public void testGujaratNews() {
        NewsCategory category = new NewsCategory();
        String result = captureOutput(category::showGujaratNews);
        assertTrue(result.contains("Gujarat News"));
        assertTrue(result.contains("Vadodara Development Project"));
    }

    @Test
    public void testNationalNews() {
        NewsCategory category = new NewsCategory();
        String result = captureOutput(category::showNationalNews);
        assertTrue(result.contains("National News"));
        assertTrue(result.contains("Education News"));
    }

    @Test
    public void testInternationalNews() {
        NewsCategory category = new NewsCategory();
        String result = captureOutput(category::showInternationalNews);
        assertTrue(result.contains("International News"));
    }

    @Test
    public void testSportsNews() {
        NewsCategory category = new NewsCategory();
        String result = captureOutput(category::showSportsNews);
        assertTrue(result.contains("Sports News"));
        assertTrue(result.contains("Cricket Latest Updates"));
    }

    @Test
    public void testEntertainmentNews() {
        NewsCategory category = new NewsCategory();
        String result = captureOutput(category::showEntertainmentNews);
        assertTrue(result.contains("Entertainment News"));
        assertTrue(result.contains("Bollywood News"));
    }

    @Test
    public void testMainMenu() {
        String input = "1\n2\n3\n4\n5\n6\nVadodara\n6\nxyz\n6\n\n9\nabc\n0\n";

        ByteArrayInputStream testInput =
                new ByteArrayInputStream(input.getBytes());

        java.io.InputStream originalInput = System.in;
        String result = "";

        try {
            System.setIn(testInput);
            result = captureOutput(() -> {
                try {
                    App.main(new String[]{});
                } catch (IllegalArgumentException e) {
                    if (e.getMessage() == null ||
                            !e.getMessage().contains("DSN is required")) {
                        throw e;
                    }
                }
            });
        } finally {
            System.setIn(originalInput);
        }

        assertTrue(result.contains("GUJARATI NEWS PORTAL"));
        assertTrue(result.contains("News Found: Vadodara Development Project"));
        assertTrue(result.contains("News Not Found!"));
        assertTrue(result.contains("Invalid Choice!"));
        assertTrue(result.contains("Please enter a valid number!"));
        assertTrue(result.contains("Thank you for using Gujarati News Portal!"));
    }
}
