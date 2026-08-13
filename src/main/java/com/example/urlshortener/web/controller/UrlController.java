package com.example.urlshortener.web.controller;

import com.example.urlshortener.services.UrlServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import com.example.urlshortener.web.model.ShortenRequest;


@RestController
@RequestMapping("/api")
public class UrlController {
    private final UrlServiceImpl service;

    public UrlController(UrlServiceImpl service) {
        this.service = service;
    }


    @PostMapping("/shorten")
    public ResponseEntity create(@RequestBody ShortenRequest req) {
        try {
            return ResponseEntity.status(201).body(service.shorten(req.getFullUrl(), req.getCustomAlias()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/{alias}")
    public RedirectView get(@PathVariable String alias) {
        String url = service.get(alias);
        if (url == null) {
            return new RedirectView("/error");
        }
        return new RedirectView(url);
    }

    @DeleteMapping("/{alias}")
    public ResponseEntity delete(@PathVariable String alias) {
        boolean deleted = service.delete(alias);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/urls")
    public ResponseEntity listAll() {
        return ResponseEntity.ok(service.listAll());
    }

}