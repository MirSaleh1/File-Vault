package com.example.filevault.mapper;


import com.example.filevault.entity.FileEntity;
import com.example.filevault.model.FileRequest;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public interface FileEntitySpecificationMapper {

    static Specification<FileEntity> toSpecification(FileRequest fileRequest) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (fileRequest.userId() != null) {
                predicates.add(cb.equal(root.get("userId"), fileRequest.userId()));
            }
            if (fileRequest.fileId() != null) {
                predicates.add(cb.equal(root.get("id"), fileRequest.fileId()));
            }
            if (fileRequest.title() != null && !fileRequest.title().isBlank()) {
                predicates.add(cb.like(
                        cb.lower(root.get("title")),
                        "%" + fileRequest.title().toLowerCase() + "%"
                ));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
