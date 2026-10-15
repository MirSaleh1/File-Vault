package com.example.filevault.repository;

import com.example.filevault.entity.FileEntity;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;


public interface FileRepository extends JpaRepository<FileEntity,Long>, JpaSpecificationExecutor<FileEntity> {
    Page<FileEntity> findAll(Specification<FileEntity> specification, Pageable pageable);
    boolean existsByFilePath(String filePath);
}
