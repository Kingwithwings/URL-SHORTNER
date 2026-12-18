package com.url.shortner.service;

import com.url.shortner.dto.UrlRequestDto;
import com.url.shortner.dto.UrlResponseDto;
import com.url.shortner.entity.Url;
import com.url.shortner.repository.UrlRepository;
import com.url.shortner.util.ShortCodeGenerator;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.net.URI;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    @Value("${app.base-url}")
    private String baseUrl;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    private void validateUrl(String originalUrl) {

    try {

        URI uri = new URI(originalUrl);

        String scheme = uri.getScheme();

        if (scheme == null ||
            (!scheme.equalsIgnoreCase("http") &&
             !scheme.equalsIgnoreCase("https")) ||
            uri.getHost() == null) {

            throw new IllegalArgumentException();
        }

    } catch (Exception e) {

        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Invalid URL. Please enter a valid HTTP or HTTPS URL."
        );
    }
}

private String generateUniqueCode() {

    String shortCode;

    do {

        shortCode = ShortCodeGenerator.generate();

    } while (urlRepository.existsByShortCode(shortCode));

    return shortCode;
}

private UrlResponseDto mapToDto(Url url) {

    String shortUrl = baseUrl + "/" + url.getShortCode();

    return new UrlResponseDto(
        url.getId(),
        url.getOriginalUrl(),
        url.getShortCode(),
        shortUrl,
        url.getCreatedAt(),
        url.getClickCount()
    );
}

public UrlResponseDto shortenUrl(UrlRequestDto request) {

     String originalUrl = request.getOriginalUrl().trim();

    validateUrl(originalUrl);

    if(request.getCustomAlias() != null && !request.getCustomAlias().isEmpty()) {
        String customAlias = request.getCustomAlias().trim();

        if(urlRepository.existsByShortCode(customAlias)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Custom alias already exists. Please choose a different alias."
            );
        }

        

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(customAlias);

       try {
    Url savedUrl = urlRepository.saveAndFlush(url);
    return mapToDto(savedUrl);

} catch (DataIntegrityViolationException e) {

    if (urlRepository.existsByShortCode(customAlias)) {
        throw new ResponseStatusException(
            HttpStatus.CONFLICT,
            "Custom alias already exists"
        );
    }

    throw e;
}
    }

   

    for (int attempt = 0; attempt < 5; attempt++) {

        String shortCode = generateUniqueCode();

        Url url = new Url();

        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);

        try {

            Url savedUrl = urlRepository.saveAndFlush(url);

            return mapToDto(savedUrl);

        } catch (DataIntegrityViolationException e) {

            if (!urlRepository.existsByShortCode(shortCode)) {
                throw e;
            }
        }
    }

    throw new ResponseStatusException(
        HttpStatus.SERVICE_UNAVAILABLE,
        "Unable to generate a unique short code. Please try again."
    );
}

@Transactional
public String getOriginalUrl(String shortCode) {

    Url url = urlRepository.findByShortCode(shortCode)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Short URL not found"
        ));

    urlRepository.incrementClickCount(shortCode);

    return url.getOriginalUrl();
}

 public UrlResponseDto getUrlStats(String shortCode){
    Url url = urlRepository.findByShortCode(shortCode).orElseThrow(() -> new ResponseStatusException(
    HttpStatus.NOT_FOUND,
    "Short URL not found"
));
    return mapToDto(url);
 }

}