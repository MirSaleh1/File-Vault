package com.example.filevault.repository;

import com.example.filevault.entity.FileDownloadAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileDownloadAuditRepository extends JpaRepository<FileDownloadAudit, Long> {
    List<FileDownloadAudit> findByUserId(Long userId);
    List<FileDownloadAudit> findByFileId(Long fileId);
}
