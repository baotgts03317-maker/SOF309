package edu.sof309.snacky;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ExtentReportExtension.class)
class SnackyRulesTest {
    @Test
    @Tag("smoke")
    void acceptsValidAccountAndProduct() {
        assertAll(
                () -> assertTrue(SnackyRules.validName("Linh Nguyen")),
                () -> assertTrue(SnackyRules.validEmail("linh@example.test")),
                () -> assertTrue(SnackyRules.validPassword("snacky123")),
                () -> assertTrue(SnackyRules.passwordsMatch("snacky123", "snacky123")),
                () -> assertTrue(SnackyRules.validProduct("Snack khoai", 25000, "Snack")));
    }

    @ParameterizedTest
    @CsvSource({"A,false", "AB,true", "123456789012345678901234567890,true", "1234567890123456789012345678901,false"})
    void checksNameBoundaries(String value, boolean expected) {
        assertEquals(expected, SnackyRules.validName(value));
    }

    @ParameterizedTest
    @CsvSource({"a@b.test,true", "missing-at.test,false", "a@b,false"})
    void checksEmailPartitions(String value, boolean expected) {
        assertEquals(expected, SnackyRules.validEmail(value));
    }

    @Test
    void checksEmailLengthBoundary() {
        assertTrue(SnackyRules.validEmail("a".repeat(96) + "@b.c"));
        assertFalse(SnackyRules.validEmail("a".repeat(97) + "@b.c"));
    }

    @ParameterizedTest
    @CsvSource({"12345,false", "123456,true", "12345678901234567890,true", "123456789012345678901,false"})
    void checksPasswordBoundaries(String value, boolean expected) {
        assertEquals(expected, SnackyRules.validPassword(value));
    }

    @Test
    void rejectsProductWithInvalidPriceOrCategory() {
        assertFalse(SnackyRules.validProduct("Snack", 0, "Snack"));
        assertFalse(SnackyRules.validProduct("Snack", 10, "Other"));
        assertTrue(SnackyRules.validProduct("Bánh", 10, "Bánh"));
        assertTrue(SnackyRules.validProduct("Kẹo", 10, "Kẹo"));
    }

    @Test
    void checksMessageBoundaries() {
        assertFalse(SnackyRules.validMessage("123456789"));
        assertTrue(SnackyRules.validMessage("1234567890"));
        assertTrue(SnackyRules.validMessage("x".repeat(500)));
        assertFalse(SnackyRules.validMessage("x".repeat(501)));
    }
}
