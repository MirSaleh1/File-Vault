package com.example.filevault.scheduler;

import com.example.filevault.repository.FileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

@Component
@Slf4j
@RequiredArgsConstructor
public class FileCleanupScheduler {

    private final FileRepository fileRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Scheduled(fixedRate = 1800000)
    public void cleanupOrphanedFiles() {
        log.info("Yetim faylların təmizlənməsi prosesi başladı...");
        Path storagePath = Paths.get(uploadDir).toAbsolutePath().normalize();

        if (!Files.exists(storagePath)) {
            log.warn("Fayl anbarı qovluğu mövcud deyil: {}", storagePath);
            return;
        }
        try (Stream<Path> stream = Files.list(storagePath)) {
            List<Path> allFilePaths = stream.toList();

            for (Path currentFilePath : allFilePaths) {
                if (Files.isRegularFile(currentFilePath)) {
                    String fullPathString = currentFilePath.toString();

                    if (!fileRepository.existsByFilePath(fullPathString)) {
                        try {
                            Files.delete(currentFilePath);
                            log.warn("Yetim fayl diskdən uğurla silindi: {}", fullPathString);
                        } catch (IOException e) {
                            log.error("Fayl silinərkən xəta baş verdi (fayl bloklanmış ola bilər): {}", fullPathString, e);
                        }
                    }
                }
            }
            log.info("Yetim faylların təmizlənməsi prosesi tamamlandı.");
        } catch (IOException e) {
            log.error("Fayl anbarı qovluğu oxunarkən xəta baş verdi: {}", storagePath, e);
        }
    }
}
