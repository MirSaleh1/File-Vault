package com.example.filevault.model;


import org.springframework.core.io.Resource;

public record FileDownloadResponse(
        Resource resource,
        String originalFileName,
        String contentType
) {}