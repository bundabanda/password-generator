package com.example.passwordgen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PasswordGeneratorTest {

    private final PasswordGenerator generator = new PasswordGenerator();

    @Test
    void generatesPasswordOfRequestedLength() {
        assertEquals(16, generator.generate(16, true, true, true).length());
    }

    @Test
    void passwordContainsOnlyAllowedCharacters() {
        String password = generator.generate(100, true, true, true);
        assertTrue(password.matches("[a-zA-Z0-9!@#$%^&*()\\-_=+\\[\\]{};:,.<>?]+"));
    }

    @Test
    void passwordWithoutDigitsContainsNoDigits() {
        String password = generator.generate(40, true, false, false);
        assertFalse(password.chars().anyMatch(Character::isDigit));
    }

    @Test
    void twoRunsGiveDifferentPasswords() {
        String first = generator.generate(32, true, true, true);
        String second = generator.generate(32, true, true, true);
        assertNotEquals(first, second);
    }

    @Test
    void rejectsZeroLength() {
        assertThrows(IllegalArgumentException.class,
                () -> generator.generate(0, true, true, true));
    }
}
