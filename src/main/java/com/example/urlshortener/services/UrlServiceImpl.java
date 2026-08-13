package com.example.urlshortener.services;

import com.example.urlshortener.entity.UrlEntity;
import com.example.urlshortener.repository.UrlRepository;
import com.example.urlshortener.web.model.UrlResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlRepository repository;
    @Value("${app.base-url}")
    private String baseUrl;

    public UrlServiceImpl(UrlRepository repository) {
        this.repository = repository;
    }

    @Override
    public String create(String fullUrl, String customAlias) {
        String alias;
        if (customAlias != null && !customAlias.isEmpty()) {
            if (repository.existsByAlias(customAlias)) {
                throw new IllegalArgumentException("Invalid input or alias already taken");
            }
            alias = customAlias;
        } else {
            alias = UUID.randomUUID().toString().substring(0, 8);
            while (repository.existsById(alias)) {
                alias = UUID.randomUUID().toString().substring(0, 8);
            }
        }
        UrlEntity entity = new UrlEntity();
        entity.setAlias(alias);
        entity.setFullUrl(fullUrl);
        repository.save(entity);
        return alias;
    }

    public Map<String, String> shorten(String fullUrl, String customAlias) {
        String alias = create(fullUrl, customAlias);
        Map<String, String> map = new HashMap<>();
        map.put("shortUrl", baseUrl + "/" + alias);
        return map;
    }

    @Override
    public String get(String alias) {
        UrlEntity entity = repository.findByAlias(alias);
        if (entity == null) {
            throw new IllegalArgumentException("Alias not found");
        }
        return entity.getFullUrl();
    }

    @Override
    public boolean delete(String alias) {
        UrlEntity entity = repository.findByAlias(alias);
        if (entity == null) {
            throw new IllegalArgumentException("Alias not found");
        }
        repository.delete(entity);
        return true;
    }

    @Override
    public List<UrlResponse> listAll() {
        List<UrlResponse> results = new ArrayList<>();
        for (UrlEntity entity : repository.findAll()) {
            results.add(new UrlResponse(
                    entity.getAlias(),
                    entity.getFullUrl(),
                    baseUrl + "/" + entity.getAlias()
            ));
        }

        return results;
    }

}