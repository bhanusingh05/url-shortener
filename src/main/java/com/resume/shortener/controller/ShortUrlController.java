package com.resume.shortener.controller;

import com.resume.shortener.dto.ShortenRequest;
import com.resume.shortener.dto.ShortenResponse;
import com.resume.shortener.service.ShortUrlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class ShortUrlController {
    private final ShortUrlService shortUrlService;

    public ShortUrlController(ShortUrlService shortUrlService) {
        this.shortUrlService = shortUrlService;
    }

    @PostMapping("/api/shorten")
    public ResponseEntity<ShortenResponse> shortenUrl(@Valid @RequestBody ShortenRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(shortUrlService.shortenUrl(request));
    }

    @GetMapping("/{code}")
    public RedirectView redirectToOriginalUrl(@PathVariable String code) {
        String originalUrl = shortUrlService.resolveUrl(code);
        RedirectView redirectView = new RedirectView();
        redirectView.setUrl(originalUrl);
        return redirectView;
    }

    @GetMapping("/api/health")
    public String health() {
        return "OK";
    }
}
