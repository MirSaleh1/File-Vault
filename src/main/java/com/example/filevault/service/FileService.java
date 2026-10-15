package com.example.filevault.service;

import com.example.filevault.config.AuditLog;
import com.example.filevault.entity.FileEntity;
import com.example.filevault.exception.ExceptionConstantEnum;
import com.example.filevault.exception.MyBusinessException;
import com.example.filevault.mapper.FileEntitySpecificationMapper;
import com.example.filevault.model.*;
import com.example.filevault.repository.FileRepository;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.UUID;

@Service
public class FileService {

    private final Path storageDirectory;
    private final FileRepository fileRepository;
    private final Tika tika = new Tika();

    public FileService(@Value("${file.upload-dir}") String uploadDir,
                       FileRepository fileRepository) throws IOException {
        this.fileRepository = fileRepository;
        this.storageDirectory = Paths.get(uploadDir).toAbsolutePath().normalize();

        if (!Files.exists(this.storageDirectory)) {
            Files.createDirectories(this.storageDirectory);
        }
    }

    public FileResponse uploadFile(MultipartFile file, FileRequest fileRequest) throws IOException, NoSuchAlgorithmException {
        if (file == null || file.isEmpty()) {
            throw new MyBusinessException(ExceptionConstantEnum.FILE_EMPTY);
        }

        validateFile(file);

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.contains(".")) {
            throw new MyBusinessException(ExceptionConstantEnum.INVALID_FILE_NAME);
        }

        String cleanOriginalName = StringUtils.cleanPath(originalFilename);
        String cleanExtension = cleanOriginalName.substring(cleanOriginalName.lastIndexOf(".")).toLowerCase();
        String storedFileName = UUID.randomUUID() + cleanExtension;
        Path filePath = storageDirectory.resolve(storedFileName);

        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        String checksum = calculateChecksum(file.getInputStream());

        FileEntity fileEntity = FileEntity.builder()
                .originalFileName(cleanOriginalName)
                .storedFileName(storedFileName)
                .contentType(file.getContentType())
                .description(fileRequest.description())
                .title(fileRequest.title())
                .category(fileRequest.category())
                .userId(fileRequest.userId())
                .checksum(checksum)
                .filePath(filePath.toString())
                .fileSize(String.valueOf(file.getSize()))
                .build();

        FileEntity savedEntity = fileRepository.save(fileEntity);

        return new FileResponse(
                savedEntity.getId(),
                savedEntity.getUserId(),
                savedEntity.getTitle(),
                savedEntity.getDescription(),
                savedEntity.getCategory(),
                savedEntity.getOriginalFileName(),
                savedEntity.getContentType(),
                savedEntity.getFileSize(),
                savedEntity.getUploadDate()
        );
    }

    public FileFilterResponse getUserFiles(FileRequest fileRequest, PagesRequest pagesRequest) {
        Pageable pageable = PageRequest.of(pagesRequest.page(), pagesRequest.size());
        Page<FileEntity> fileEntityPage = fileRepository.findAll(
                FileEntitySpecificationMapper.toSpecification(fileRequest),
                pageable
        );
        return FileFilterResponse.mapToFileFilterResponse(fileEntityPage);
    }

    @AuditLog
    public FileDownloadResponse downloadFile(Long fileId, Long userId) throws MalformedURLException {
        FileEntity fileEntity = getFileEntityForDownload(fileId, userId);
        Resource resource = new UrlResource(Paths.get(fileEntity.getFilePath()).toUri());

        if (!resource.exists()) {
            throw new MyBusinessException(ExceptionConstantEnum.FILE_NOT_FOUND_ON_DISK);
        }

        return new FileDownloadResponse(
                resource,
                fileEntity.getOriginalFileName(),
                fileEntity.getContentType()
        );
    }

    public void validateFile(MultipartFile file) throws IOException {
        String detectedType = tika.detect(file.getInputStream());

        List<String> allowedTypes = List.of(
                "application/pdf",
                "image/png",
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
        );
        if (!allowedTypes.contains(detectedType)) {
            throw new MyBusinessException(ExceptionConstantEnum.UNSUPPORTED_FILE_TYPE);
        }
    }

    private FileEntity getFileEntityForDownload(Long fileId, Long userId) {
        FileEntity fileEntity = fileRepository.findById(fileId)
                .orElseThrow(() -> new MyBusinessException(ExceptionConstantEnum.FILE_NOT_FOUND));

        if (!fileEntity.getUserId().equals(userId)) {
            throw new MyBusinessException(ExceptionConstantEnum.UNAUTHORIZED_FILE_ACCESS);
        }
        return fileEntity;
    }

    private String calculateChecksum(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] buffer = new byte[8192];
        int bytesRead;
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            digest.update(buffer, 0, bytesRead);
        }
        byte[] hashBytes = digest.digest();
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
