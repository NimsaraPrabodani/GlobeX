
package com.globemate.globemate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //tells Spring that this class handles web requests and returns response data.
public class HomeController {

    @GetMapping("/") //maps HTTP GET requests to the root URL /
    public String home() { //returns a message to the browser
        return "Welcome to GlobeX! Your application is running.";
    }
}

