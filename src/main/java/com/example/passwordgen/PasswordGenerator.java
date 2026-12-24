package com.example.passwordgen;

import java.security.SecureRandom;

public class PasswordGenerator {

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.<>?";

    private final SecureRandom random = new SecureRandom();

    public String generate(int length, boolean useUppercase, boolean useDigits, boolean useSymbols) {
        if (length < 1) {
            throw new IllegalArgumentException("Длина пароля должна быть не меньше 1");
        }

        StringBuilder alphabet = new StringBuilder(LOWERCASE);
        if (useUppercase) alphabet.append(UPPERCASE);
        if (useDigits) alphabet.append(DIGITS);
        if (useSymbols) alphabet.append(SYMBOLS);

        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            password.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }
        return password.toString();
    }
}
