package com.example.urlshortener.web.model;

public record UrlResponse(
        String alias,
        String fullUrl,
        String shortUrl
) {}