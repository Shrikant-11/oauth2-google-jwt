package com.example.demo.controller;

import com.example.demo.security.JwtUtil;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;
import java.util.Map;

@RestController
public class
UserController {
    @GetMapping("/api/hello")
    public String hello() {
        return "Hello from secured endpoint!";
    }

    @GetMapping("/token")
    public Map<String, String> token(OAuth2AuthenticationToken authToken) {
        OAuth2User user = authToken.getPrincipal();  // ✅ get OAuth2User from token
        String email = user.getAttribute("email");
        String token = JwtUtil.generateToken(email);
        return Map.of("email", email, "token", token);
    }
}
