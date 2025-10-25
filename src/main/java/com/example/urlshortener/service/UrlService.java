package com.example.urlshortener.service;

import com.example.urlshortener.model.ShortUrl;
import com.example.urlshortener.repository.ShortUrlRepository;
import com.example.urlshortener.util.Base62;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;

@Service
public class UrlService {
    private final ShortUrlRepository repository;
    public UrlService(ShortUrlRepository repository) {
        this.repository = repository;
    }
    private void validateUrl(String url) {
        try {
            URI uri = new URI(url);
            if (uri.getScheme() == null) {
                throw new IllegalArgumentException("URL must include a scheme (http:// or https://)");
            }
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid URL: " + e.getMessage());
        }
    }
    @Transactional
    public ShortUrl createShortUrl(String originalUrl, String hostBase) {
        validateUrl(originalUrl);
        ShortUrl temp = new ShortUrl();
        temp.setOriginalUrl(originalUrl);
        ShortUrl saved = repository.save(temp);
        String code = Base62.encode(saved.getId());
        saved.setShortCode(code);
        return repository.save(saved);
    }
    @Transactional
    public Optional<ShortUrl> incrementAndGet(String shortCode) {
        Optional<ShortUrl> opt = repository.findByShortCode(shortCode);
        opt.ifPresent(s -> {
            s.setClickCount(s.getClickCount() + 1);
            repository.save(s);
        });
        return opt;
    }
    public Optional<ShortUrl> findByCode(String shortCode) {
        return repository.findByShortCode(shortCode);
    }
}