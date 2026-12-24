package com.gujaratinews;

import static org.junit.Assert.assertTrue;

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
}