package com.example.filevault.model;

import java.time.LocalDateTime;

public record FileRequest(Long fileId,
                          Long userId,
                          String category,
                          String title,
                          String description,
                          String contentType) {
}
