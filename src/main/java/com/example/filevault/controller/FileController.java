package com.example.filevault.controller;

import com.example.filevault.model.FileDownloadResponse;
import com.example.filevault.model.FileFilterResponse;
import com.example.filevault.model.FileRequest;
import com.example.filevault.model.FileResponse;
import com.example.filevault.model.PagesRequest;
import com.example.filevault.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FileResponse> uploadFile(
            @RequestPart("file") MultipartFile file,
            @RequestPart("data") FileRequest fileRequest) throws IOException, NoSuchAlgorithmException {
        FileResponse response = fileService.uploadFile(file, fileRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<FileFilterResponse> listFiles(
            @ModelAttribute FileRequest fileRequest,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        PagesRequest pagesRequest = new PagesRequest(page, size);
        FileFilterResponse response = fileService.getUserFiles(fileRequest, pagesRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable("id") Long id,
            @RequestParam("userId") Long userId) throws MalformedURLException {
        FileDownloadResponse downloadResponse = fileService.downloadFile(id, userId);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(downloadResponse.contentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + downloadResponse.originalFileName() + "\"")
                .body(downloadResponse.resource());
    }
}
