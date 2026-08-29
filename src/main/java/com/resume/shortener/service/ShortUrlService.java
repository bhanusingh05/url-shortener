package com.resume.shortener.service;

import com.resume.shortener.dto.ShortenRequest;
import com.resume.shortener.dto.ShortenResponse;
import com.resume.shortener.entity.ShortUrl;
import com.resume.shortener.repository.ShortUrlRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ShortUrlService {
    private final ShortUrlRepository shortUrlRepository;

    public ShortUrlService(ShortUrlRepository shortUrlRepository) {
        this.shortUrlRepository = shortUrlRepository;
    }

    public ShortenResponse shortenUrl(ShortenRequest request) {
        String originalUrl = request.getOriginalUrl();
        String code = generateCode();
        ShortUrl shortUrl = new ShortUrl(code, originalUrl);
        shortUrlRepository.save(shortUrl);
        String shortUrlValue = "http://localhost:8081/" + code;
        return new ShortenResponse(code, shortUrlValue);
    }

    public String resolveUrl(String code) {
        Optional<ShortUrl> url = shortUrlRepository.findByCode(code);
        if (url.isEmpty()) {
            throw new IllegalArgumentException("Short code not found: " + code);
        }
        return url.get().getOriginalUrl();
    }

    private String generateCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 7; i++) {
            int index = (int) (Math.random() * chars.length());
            code.append(chars.charAt(index));
        }
        return code.toString();
    }
}
