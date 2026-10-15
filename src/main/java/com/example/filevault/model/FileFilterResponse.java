package com.example.filevault.model;

import com.example.filevault.entity.FileEntity;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;

public record FileFilterResponse(
        List<FileResponse>files,
        Long totalCount,
        Integer totalPages,
        Integer currentPage,
        Integer pageSize,
        Boolean hasNextPage
) { public static FileFilterResponse mapToFileFilterResponse(Page<FileEntity> pageInfo) {
    return new FileFilterResponse(
            pageInfo.stream()
                    .map(f -> new FileResponse(
                            f.getId(),
                            f.getUserId(),
                            f.getTitle(),
                            f.getDescription(),
                            f.getCategory(),
                            f.getOriginalFileName(),
                            f.getContentType(),
                            f.getFileSize(),
                            f.getUploadDate()
                    )).toList(),
            pageInfo.getTotalElements(),
            pageInfo.getTotalPages(),
            pageInfo.getNumber(),
            pageInfo.getSize(),
            pageInfo.hasNext()
    );
}
}
