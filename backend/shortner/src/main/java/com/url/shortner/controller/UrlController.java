package com.url.shortner.controller;

import com.url.shortner.dto.UrlRequestDto;
import com.url.shortner.dto.UrlResponseDto;
import com.url.shortner.service.UrlService;
import com.url.shortner.entity.Url;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.CacheControl;
import org.springframework.web.bind.annotation.*;



import java.net.URI;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/api/urls")
    public ResponseEntity<UrlResponseDto> shortenUrl(
            @Valid @RequestBody UrlRequestDto request) {

        UrlResponseDto response =
            urlService.shortenUrl(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

@GetMapping("/{shortCode:[a-zA-Z0-9_-]{4,20}}")
    public ResponseEntity<Void> redirect(
            @PathVariable("shortCode") String shortCode) {

        String originalUrl =
            urlService.getOriginalUrl(shortCode);

        return ResponseEntity
            .status(HttpStatus.FOUND)
            .location(URI.create(originalUrl))
            .cacheControl(CacheControl.noStore())
            .build();
    }
    
    @GetMapping("/api/urls/{shortCode}/stats")
    public ResponseEntity<UrlResponseDto> getUrlStats(
    @PathVariable("shortCode") String shortCode
){
    UrlResponseDto responseDto = urlService.getUrlStats(shortCode);
    if(responseDto == null){
        return ResponseEntity.notFound().build();
    }
    
    return ResponseEntity.ok(responseDto);
}
}