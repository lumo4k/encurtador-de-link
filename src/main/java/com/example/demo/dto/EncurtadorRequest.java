package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Pattern;

public class EncurtadorRequest {
    private String originalUrl;
    @Pattern(regexp = "^[a-zA-Z0-9-]*$", message = "O shortcode não pode conter espaços ou caracteres especiais além de hífens")
    private String shortcode;

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getShortcode() {
        return shortcode;
    }

    public void setShortcode(String shortcode) {
        this.shortcode = shortcode;
    }
}
