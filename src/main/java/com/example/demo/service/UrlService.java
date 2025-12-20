package com.example.demo.service;

import com.example.demo.entities.UrlMapping;
import com.example.demo.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    public UrlMapping encurtarUrl(String originalUrl, String customAlias) {
        String codigoFinal;

        if (customAlias != null && !customAlias.isEmpty()) {
            if (urlRepository.findByShortCode(customAlias).isPresent()) {
                throw new IllegalArgumentException("This code is already in use! Please, choose another one.");
            }
            codigoFinal = customAlias.trim().replaceAll("\\s", "-");
        } else {
            codigoFinal = UUID.randomUUID().toString().substring(0,6);
        }

        UrlMapping novaUrl = new UrlMapping();
        novaUrl.setOriginalUrl(originalUrl);
        novaUrl.setShortCode(codigoFinal);

        return urlRepository.save(novaUrl);
    }

    public String obterUrlOriginal(String shortCode) {
        UrlMapping url = urlRepository.findByShortCode(shortCode).orElseThrow(() -> new RuntimeException("Link not found."));
        return url.getOriginalUrl();
    }
}
