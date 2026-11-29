package com.example.AIPractice.controller;

import com.example.AIPractice.service.PalindromeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/palindrome")
public class PalindromeController {

    private final PalindromeService palindromeService;

    public PalindromeController(PalindromeService palindromeService) {
        this.palindromeService = palindromeService;
    }

    @GetMapping({"", "/check"})
    public PalindromeResponse checkPalindrome(@RequestParam(required = false) String text) {
        return new PalindromeResponse(text, palindromeService.isPalindrome(text));
    }

    @PostMapping({"", "/check"})
    public PalindromeResponse checkPalindrome(@RequestBody PalindromeRequest request) {
        String text = request == null ? null : request.text();
        return new PalindromeResponse(text, palindromeService.isPalindrome(text));
    }

    public record PalindromeRequest(String text) {
    }

    public record PalindromeResponse(String text, boolean palindrome) {
    }
}
