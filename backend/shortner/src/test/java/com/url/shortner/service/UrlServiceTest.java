package com.url.shortner.service;

import com.url.shortner.repository.UrlRepository;
import com.url.shortner.dto.UrlRequestDto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import com.url.shortner.entity.Url;
import com.url.shortner.dto.UrlResponseDto;
import org.springframework.test.util.ReflectionTestUtils;
import org.junit.jupiter.api.BeforeEach;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UrlServiceTest {

    @Mock
    private UrlRepository urlRepository;

    @InjectMocks
    private UrlService urlService;

    @Test
void testDuplicateCustomAlias() {

    // Arrange
    UrlRequestDto request = new UrlRequestDto();

    request.setOriginalUrl("https://www.google.com");
    request.setCustomAlias("mygoogle");

    when(urlRepository.existsByShortCode("mygoogle"))
        .thenReturn(true);

    // Act
    ResponseStatusException exception = assertThrows(
        ResponseStatusException.class,
        () -> urlService.shortenUrl(request)
    );

    // Assert
    assertEquals(
        HttpStatus.CONFLICT,
        exception.getStatusCode()
    );
}

@Test
void testInvalidOriginalUrl() {

    // Arrange
    UrlRequestDto request = new UrlRequestDto();
    request.setOriginalUrl("invalid-url");

    // Act
    ResponseStatusException exception = assertThrows(
        ResponseStatusException.class,
        () -> urlService.shortenUrl(request)
    );

    // Assert
    assertEquals(
        HttpStatus.BAD_REQUEST,
        exception.getStatusCode()
    );
}

@Test
void testShortCodeNotFound() {

    // Arrange
    String shortCode = "abc123";

    when(urlRepository.findByShortCode(shortCode))
        .thenReturn(Optional.empty());

    // Act
    ResponseStatusException exception = assertThrows(
        ResponseStatusException.class,
        () -> urlService.getOriginalUrl(shortCode)
    );

    // Assert
    assertEquals(
        HttpStatus.NOT_FOUND,
        exception.getStatusCode()
    );
}

@BeforeEach
void setUp() {
    ReflectionTestUtils.setField(
        urlService,
        "baseUrl",
        "http://localhost:8080"
    );
}

@Test
void testSuccessfulCustomAlias() {

    // Arrange
    UrlRequestDto request = new UrlRequestDto();

    request.setOriginalUrl("https://www.google.com");
    request.setCustomAlias("mygoogle");

    when(urlRepository.existsByShortCode("mygoogle"))
        .thenReturn(false);

    when(urlRepository.saveAndFlush(any(Url.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    // Act
    UrlResponseDto response = urlService.shortenUrl(request);

    // Assert
    assertEquals("mygoogle", response.getShortCode());

    assertEquals(
        "https://www.google.com",
        response.getOriginalUrl()
    );

    assertEquals(
        "http://localhost:8080/mygoogle",
        response.getShortUrl()
    );
}

@Test
void testSuccessfulRandomCode(){
    
    // Arrange
    UrlRequestDto request = new UrlRequestDto();

    request.setOriginalUrl("https://www.example.com");

    when(urlRepository.existsByShortCode(anyString()))
        .thenReturn(false);

    when(urlRepository.saveAndFlush(any(Url.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    // Act
    UrlResponseDto response = urlService.shortenUrl(request);

    // Assert
    assertNotNull(response.getShortCode());
    assertEquals(
        "https://www.example.com",
        response.getOriginalUrl()
    );
    assertEquals(
        "http://localhost:8080/" + response.getShortCode(),
        response.getShortUrl()
    );
    assertEquals(6, response.getShortCode().length());
    assertTrue(
    response.getShortCode().matches("[a-zA-Z0-9]{6}")
);
}

@Test
void testSuccessfulUrlRetrieval() {
    // Arrange

     Url request = new Url();

    request.setOriginalUrl("https://www.example.com");
    request.setShortCode("example");

     when(urlRepository.findByShortCode("example"))
    .thenReturn(Optional.of(request));

    // Act

    String result = urlService.getOriginalUrl("example");
   

    // Assert
     assertEquals(
        "https://www.example.com",
        result
    );
    
   verify(urlRepository).incrementClickCount("example");
    
    
}

}