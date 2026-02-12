package com.ali.logservice.service;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Service
public class SignatureService {

    public String generateSignature(String serviceName, String level, String message) {

        if (!"ERROR".equalsIgnoreCase(level)) {
            return null;
        }

        String base = serviceName + extractErrorType(message);

        return sha256(base);
    }

    private String extractErrorType(String message) {
        if (message == null) return "";

        String[] parts = message.split(" ");
        return parts.length > 0 ? parts[0] : message;
    }

    private String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error generating signature", e);
        }
    }
}
