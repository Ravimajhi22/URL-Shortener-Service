package com.example.urlshortener.controller;

import com.example.urlshortener.service.UrlService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class RedirectController {
    private final UrlService service;
    public RedirectController(UrlService service) {
        this.service = service;
    }
    @GetMapping("/{code}")
    public ResponseEntity<?> redirect(@PathVariable String code) {
        return service.incrementAndGet(code)
                .map(shortUrl -> {
                    HttpHeaders headers = new HttpHeaders();
                    headers.setLocation(java.net.URI.create(shortUrl.getOriginalUrl()));
                    return ResponseEntity.status(302).headers(headers).build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}