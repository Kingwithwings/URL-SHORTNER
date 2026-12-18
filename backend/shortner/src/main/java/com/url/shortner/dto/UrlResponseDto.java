package com.url.shortner.dto;

import java.time.LocalDateTime;

public class UrlResponseDto {

    private Long id;
    private String originalUrl;
    private String shortCode;
    private String shortUrl;
    private LocalDateTime createdAt;
    private Long clickCount;

    public UrlResponseDto(
            Long id,
            String originalUrl,
            String shortCode,
            String shortUrl,
            LocalDateTime createdAt,
            Long clickCount) {

        this.id = id;
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.shortUrl = shortUrl;
        this.createdAt = createdAt;
        this.clickCount = clickCount;
    }

    public Long getId() {
        return id;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Long getClickCount() {
        return clickCount;
    }
}