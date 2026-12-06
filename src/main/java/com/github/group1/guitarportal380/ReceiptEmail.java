
package com.github.group1.guitarportal380;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class ReceiptEmail {
    private ReceiptEmail() {}

    // Replace the two placeholders with IDs from your EmailJS dashboard.
    private static final String SERVICE_ID = "service_guitarhub";
    private static final String TEMPLATE_ID = "template_3t5lcu6";
    private static final String PUBLIC_KEY = "R-VZIMO07O9rfFz9e";

    private static String json(String s) {
        StringBuilder b = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"' -> b.append("\\\"");
                case '\\' -> b.append("\\\\");
                case '\n' -> b.append("\\n");
                case '\r' -> b.append("\\r");
                case '\t' -> b.append("\\t");
                default -> {
                    if (c < 32) b.append(String.format("\\u%04x", (int)c));
                    else b.append(c);
                }
            }
        }
        return b.append('"').toString();
    }

    public static void send(String toEmail, String studentName,
            String receiptText) throws Exception {
        if (TEMPLATE_ID.startsWith("REPLACE_") ||
                PUBLIC_KEY.startsWith("REPLACE_")) {
            throw new IllegalStateException(
                "Set your EmailJS Template ID and Public Key in ReceiptEmail.java");
        }

        String payload = "{" +
            "\"service_id\":" + json(SERVICE_ID) + "," +
            "\"template_id\":" + json(TEMPLATE_ID) + "," +
            "\"user_id\":" + json(PUBLIC_KEY) + "," +
            "\"template_params\":{" +
                "\"to_email\":" + json(toEmail) + "," +
                "\"student_name\":" + json(studentName) + "," +
                "\"receipt_text\":" + json(receiptText) +
            "}}";

        HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.emailjs.com/api/v1.0/email/send"))
            .timeout(Duration.ofSeconds(25))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(payload, StandardCharsets.UTF_8))
            .build();

        HttpResponse<String> response = client.send(request,
            HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

        if (response.statusCode() != 200) {
            throw new IOException("EmailJS rejected request (HTTP " +
                response.statusCode() + "): " + response.body());
        }
    }
}