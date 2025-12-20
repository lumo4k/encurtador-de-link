package com.example.demo.dto;

import jakarta.validation.constraints.Pattern;

public class EncurtadorRequest {
    private String originalUrl;
    @Pattern(regexp = "^[a-zA-Z0-9-]*$", message = "O shortcode não pode conter espaços ou caracteres especiais além de hífens")
    private String customAlias;

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getCustomAlias() {
        return customAlias;
    }

    public void setCustomAlias(String customAlias) {
        this.customAlias = customAlias;
    }
}
