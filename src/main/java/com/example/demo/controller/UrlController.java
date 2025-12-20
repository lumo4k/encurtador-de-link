package com.example.demo.controller;

import com.example.demo.dto.EncurtadorRequest;
import com.example.demo.entities.UrlMapping;
import com.example.demo.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/encurtar")
    public ResponseEntity<Object> encurtar (@RequestBody @Valid EncurtadorRequest request) {
        try {
            UrlMapping result = urlService.encurtarUrl(request.getOriginalUrl(), request.getCustomAlias());

            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirecionar(@PathVariable String shortCode) {
        try {
            String urlOriginal = urlService.obterUrlOriginal(shortCode);

            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(urlOriginal))
                    .build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
