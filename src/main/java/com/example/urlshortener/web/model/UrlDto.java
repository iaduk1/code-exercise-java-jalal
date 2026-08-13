package com.example.urlshortener.web.model;

import lombok.Getter;

@Getter
public class UrlDto {
    private String originalUrl;

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }
}