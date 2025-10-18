package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return """
        <h2>✅ Welcome to OAuth2 + JWT Demo</h2>
        <p>Login successful! Now you can call:</p>
        <ul>
          <li><a href="token">Get your JWT token</a></li>
          <li>Then call <code>/api/hello</code> with the token in Authorization header.</li>
        </ul>
        """;
    }
}
