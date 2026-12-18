package com.url.shortner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import jakarta.validation.constraints.Pattern;

public class UrlRequestDto {

    @NotBlank(message = "Original URL is required")
    @Size(max = 4096, message = "URL is too long")
    private String originalUrl;
    
   @Pattern(
    regexp = "^[a-zA-Z0-9_-]{4,20}$",
    message = "Alias must contain 4-20 valid characters"
)
private String customAlias;

    public UrlRequestDto() {
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getCustomAlias() {
        return customAlias;
    }

    public void setCustomAlias(String customAlias) {
        this.customAlias = customAlias;
    }
}