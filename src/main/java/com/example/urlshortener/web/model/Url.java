//package com.example.urlshortener.web.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "urls")
//public class Url {
//    @Id
//    private String shortCode;  // This IS the ID
//
//    @Column(nullable = false, length = 2048)
//    private String originalUrl;
//
//    public String getShortCode() { return shortCode; }
//    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
//
//    public String getOriginalUrl() { return originalUrl; }
//    public void setOriginalUrl(String originalUrl) { this.originalUrl = originalUrl; }
//}