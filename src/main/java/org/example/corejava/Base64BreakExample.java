package org.example.corejava;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Base64BreakExample {
    public static void main(String[] args) {
        String originalData = "{id:14+9/2}";
        System.out.println("--- 1. STARTING DATA ---");
        System.out.println("Original: " + originalData);

        // ==========================================
        // SCENARIO A: Standard Base64 (The Broken Way)
        // ==========================================
        System.out.println("\n--- 2. SCENARIO A: STANDARD BASE64 ---");
        String standardEncoded = Base64.getEncoder().encodeToString(originalData.getBytes(StandardCharsets.UTF_8));
        System.out.println("Encoded String: " + standardEncoded); // e2lkOjE0KzkvMn0=

        try {
            // Simulating what happens when this string travels through a URL/Web Server
            // The web server auto-decodes URL parameters, changing '+' into a space
            String receivedByServer = URLDecoder.decode(standardEncoded, StandardCharsets.UTF_8);
            System.out.println("What Server Receives (Notice the space): " + receivedByServer);

            // Now your backend application tries to decode the corrupted Base64 string
            byte[] brokenDecodedBytes = Base64.getDecoder().decode(receivedByServer);
            System.out.println("Decoded: " + new String(brokenDecodedBytes, StandardCharsets.UTF_8));
        } catch (IllegalArgumentException e) {
            System.out.println("❌ CRASHED! Java threw an Exception: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ==========================================
        // SCENARIO B: Base64URL (The Correct Way)
        // ==========================================
        System.out.println("\n--- 3. SCENARIO B: BASE64URL (URL SAFE) ---");
        // We use getUrlEncoder() and remove padding
        String urlEncoded = Base64.getUrlEncoder().withoutPadding().encodeToString(originalData.getBytes(StandardCharsets.UTF_8));
        System.out.println("Encoded String: " + urlEncoded); // e2lkOjE0KzkvMn0 (Safe! No +, /, or =)

        try {
            // Simulating traveling through the same web server layer
            String receivedByServerSafe = URLDecoder.decode(urlEncoded, StandardCharsets.UTF_8);
            System.out.println("What Server Receives: " + receivedByServerSafe);

            // Your backend decodes it using the URL Decoder
            byte[] safeDecodedBytes = Base64.getUrlDecoder().decode(receivedByServerSafe);
            System.out.println("✅ SUCCESS! Decoded back to: " + new String(safeDecodedBytes, StandardCharsets.UTF_8));
        } catch (Exception e) {
            System.out.println("❌ Failed: " + e.getMessage());
        }
    }
}

