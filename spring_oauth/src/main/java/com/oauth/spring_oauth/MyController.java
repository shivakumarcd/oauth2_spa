package com.oauth.spring_oauth;

import java.util.Map;

import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class MyController {
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(MyController.class);
    //Testing switch and new branch commit
    //2nd commit to see if this appears in same PR ater creating PR
    @GetMapping("/api/me")
    public Map<String, Object> me(@AuthenticationPrincipal Jwt jwt) {
        if (null != jwt) {
            return Map.of(
                    "sub", jwt.getSubject(),
                    "username", jwt.getClaimAsString("preferred_username"),
                    "email", jwt.getClaimAsString("email")
            );
        } else {
            return Map.of("jwt error", "Jwt null");
        }
    }

    @GetMapping("/public/test")
    public Map<String, String> publicEndpoint() {
        log.info("In public api");
        return Map.of("message", "Anyone can see this, no login needed");
    }
}