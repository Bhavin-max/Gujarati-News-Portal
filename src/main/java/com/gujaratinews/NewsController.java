
package com.gujaratinews;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NewsController {

    @GetMapping("/news")
    public String getNews() {
        return "Latest Gujarati News: Vadodara Development Project";
    }
}
