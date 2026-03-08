package com.ingstech.auth.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.PublicKey;
import java.util.Base64;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class KeyController {

    private final PublicKey publicKey;

    @GetMapping("/auth/public-key")
    public Map<String, String> getPublicKey() {

        String key = Base64.getEncoder().encodeToString(publicKey.getEncoded());

        return Map.of("publicKey", key);
    }
}