
package com.gujaratinews;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {

    @Test
    public void testAddition() {
        int a = 10;
        int b = 20;

        int result = a + b;

        assertEquals(30, result);
    }

    @Test
    public void testNewsHeadline() {
        String headline = "Vadodara Development Project";

        assertEquals("Vadodara Development Project", headline);
    }
}
