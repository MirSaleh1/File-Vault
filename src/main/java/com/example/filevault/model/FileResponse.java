package com.example.filevault.model;

import java.time.LocalDateTime;

public record FileResponse(
        Long fileId,
        Long userId,
        String title,
        String description,
        String category,
        String fileName,
        String contentType,
        String fileSize,
        LocalDateTime localDateTime
) {
}
