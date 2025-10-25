package com.example.urlshortener.controller;

import com.example.urlshortener.model.ShortUrl;
import com.example.urlshortener.service.UrlService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrlController {
    private final UrlService service;
    public UrlController(UrlService service) {
        this.service = service;
    }
    record CreateRequest(@NotBlank String url) {}
    @PostMapping("/shorten")
    public ResponseEntity<?> shorten(@RequestBody CreateRequest req, @RequestHeader(value = "Host", required = false) String host) {
        ShortUrl created = service.createShortUrl(req.url(), host);
        String base = (host == null || host.isBlank()) ? "http://localhost:8080" : "http://" + host;
        String shortUrl = base + "/" + created.getShortCode();
        return ResponseEntity.ok(Map.of(
                "id", created.getId(),
                "originalUrl", created.getOriginalUrl(),
                "shortCode", created.getShortCode(),
                "shortUrl", shortUrl,
                "clickCount", created.getClickCount(),
                "createdAt", created.getCreatedAt()
        ));
    }
    @GetMapping("/info/{code}")
    public ResponseEntity<?> info(@PathVariable String code) {
        return service.findByCode(code)
                .map(s -> ResponseEntity.ok(Map.of(
                        "id", s.getId(),
                        "originalUrl", s.getOriginalUrl(),
                        "shortCode", s.getShortCode(),
                        "clickCount", s.getClickCount(),
                        "createdAt", s.getCreatedAt()
                )))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}