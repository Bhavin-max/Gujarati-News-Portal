
package com.gujaratinews;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class NewsControllerTest {

    @Test
    public void testGetNews() {

        NewsController controller = new NewsController();

        String result = controller.getNews();

        assertEquals(
            "Latest Gujarati News: Vadodara Development Project",
            result
        );
    }
}
