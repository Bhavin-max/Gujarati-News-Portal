
package com.gujaratinews;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.Test;

public class AppTest {

    @Test
    public void testGujaratNews() {
        NewsCategory category = new NewsCategory();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        category.showGujaratNews();
se
        System.setOut(System.out);

        assertTrue(output.toString().contains("Gujarat News"));
        assertTrue(output.toString().contains("Vadodara Development Project"));
    }

    @Test
    public void testNationalNews() {
        NewsCategory category = new NewsCategory();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            category.showNationalNews();
        } finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("National News"));
        assertTrue(output.toString().contains("Education News"));
    }

    @Test
    public void testInternationalNews() {
        NewsCategory category = new NewsCategory();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            category.showInternationalNews();
        } finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("International News"));
    }

    @Test
    public void testSportsNews() {
        NewsCategory category = new NewsCategory();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            category.showSportsNews();
        } finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("Cricket Latest Updates"));
    }

    @Test
    public void testEntertainmentNews() {
        NewsCategory category = new NewsCategory();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            category.showEntertainmentNews();
        } finally {
            System.setOut(original);
        }

        assertTrue(output.toString().contains("Bollywood News"));
    }
}