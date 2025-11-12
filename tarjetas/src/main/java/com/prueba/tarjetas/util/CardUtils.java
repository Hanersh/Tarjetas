package com.prueba.tarjetas.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.Random;

public class CardUtils {

    private static final Random random = new Random();

    public static String generateIdentifier(String pan, LocalDate date) {
        String input = pan + "-" + date.toString();
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));

            StringBuilder hex = new StringBuilder();
            for (int i = 0; i < 16 && i < hash.length; i++) {
                hex.append(String.format("%02x", hash[i]));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error generando por el identificador", e);
        }
    }

    public static int randomValidationNumber() {
        return random.nextInt(100) + 1; // de 1 a 100
    }

    public static String maskPan(String pan) {
        if (pan == null || pan.length() < 4) {
            return "****";
        }
        String ultimos4 = pan.substring(pan.length() - 4);
        return "*".repeat(pan.length() - 4) + ultimos4;
    }
}
