package com.example.urlshortener;

import com.example.urlshortener.entity.UrlEntity;
import com.example.urlshortener.repository.UrlRepository;

import com.example.urlshortener.services.UrlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
class UrlShortenerImplTests {

    private UrlServiceImpl service;

    @Mock
    private UrlRepository repository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new UrlServiceImpl(repository);
    }

    @Test
    void testGetExistingAlias() {

        UrlEntity entity = new UrlEntity();
        entity.setFullUrl("https://website.com");

        when(repository.findByAlias("test")).thenReturn(entity);

        String url = service.get("test");

        assertEquals("https://website.com", url);

    }

    @Test
    void testGetNonExistingAlias() {

        when(repository.findByAlias("Alias not found")).thenReturn(null);
    }


    @Test
    void testDeleteAlias() {
        UrlEntity entity = new UrlEntity();
        when(repository.findByAlias("test alias")).thenReturn(entity);

        boolean deleted = service.delete("test alias");
        assertTrue(deleted);

    }

    @Test
    void testDeleteNonExistingAlias() {

        when(repository.findByAlias("test alias")).thenReturn(null);
    }

    @Test
    void testCreateWithCustomAlias() {
        when(repository.existsByAlias("myalias")).thenReturn(false);
        assertEquals("myalias", service.create("https://website.com", "myalias"));
        verify(repository).save(any(UrlEntity.class));
    }


    @Test
    void testCreateWithGeneratedAlias() {
        when(repository.existsById(any())).thenReturn(false);
        String alias = service.create("https://website.com", null);
        assertNotNull(alias);
        assertEquals(8, alias.length());
        verify(repository).save(any(UrlEntity.class));
    }

    @Test
    void testDeleteExistingAlias() {
        UrlEntity entity = new UrlEntity();
        when(repository.findByAlias("test")).thenReturn(entity);
        assertTrue(service.delete("test"));
        verify(repository).delete(entity);
    }

    @Test
    void testCreateWithDuplicateAlias() {
        when(repository.existsByAlias("taken")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () ->
                service.create("https://website.com", "taken")
        );
    }

}
