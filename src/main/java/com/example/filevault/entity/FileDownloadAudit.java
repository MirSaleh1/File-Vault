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
@Table(name = "file_download_audit")
public class FileDownloadAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long fileId;

    @Column(nullable = false)
    private Long userId;

    private String originalFileName;

    private String clientIp;

    @Builder.Default
    @Setter(AccessLevel.NONE)
    private LocalDateTime downloadTimestamp = LocalDateTime.now();
}
