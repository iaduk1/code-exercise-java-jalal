package com.example.urlshortener.services;

import com.example.urlshortener.web.model.UrlResponse;

import java.util.List;
import java.util.Map;

public interface UrlService {


    boolean delete(String alias);

    List<UrlResponse> listAll();

    String create(String fullUrl, String customAlias);

    Map<String, String> shorten(String fullUrl, String customAlias);

    String get(String shortCode);
}