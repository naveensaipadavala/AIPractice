package com.example.AIPractice.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PalindromeServiceTests {

    private final PalindromeService service = new PalindromeService();

    @Test
    void recognizesSimplePalindrome() {
        assertTrue(service.isPalindrome("madam"));
    }

    @Test
    void ignoresCaseAndPunctuation() {
        assertTrue(service.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void rejectsNonPalindrome() {
        assertFalse(service.isPalindrome("spring boot"));
    }

    @Test
    void rejectsNullAndEmptyText() {
        assertFalse(service.isPalindrome(null));
        assertFalse(service.isPalindrome(" --- "));
    }
}
