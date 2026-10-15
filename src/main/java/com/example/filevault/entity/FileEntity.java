package com.example.filevault.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "file_entity")
public class FileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String originalFileName;
    private String storedFileName;
    private String filePath;
    private String fileSize;
    private String contentType;
    private String title;
    private String description;
    private String category;
    private String checksum;
    private Long userId;
    @Builder.Default
    @Setter(AccessLevel.NONE)
    private LocalDateTime uploadDate=LocalDateTime.now();
}
