package com.example.filevault.config;

import com.example.filevault.entity.FileDownloadAudit;
import com.example.filevault.model.FileDownloadResponse;
import com.example.filevault.repository.FileDownloadAuditRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class FileAuditAspect {

    private final FileDownloadAuditRepository auditRepository;

    @AfterReturning(value = "@annotation(AuditLog)", returning = "result")
    public void logFileDownload(JoinPoint joinPoint, Object result) {
        try {
            Object[] args = joinPoint.getArgs();
            Long fileId = (args.length > 0 && args[0] instanceof Long) ? (Long) args[0] : null;
            Long userId = (args.length > 1 && args[1] instanceof Long) ? (Long) args[1] : null;

            String originalFileName = null;
            if (result instanceof FileDownloadResponse downloadResponse) {
                originalFileName = downloadResponse.originalFileName();
            }

            String clientIp = "UNKNOWN";
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                clientIp = request.getRemoteAddr();
            }

            FileDownloadAudit audit = FileDownloadAudit.builder()
                    .fileId(fileId)
                    .userId(userId)
                    .originalFileName(originalFileName)
                    .clientIp(clientIp)
                    .build();

            auditRepository.save(audit);
            log.info("Audit log uğurla yazıldı: FileId={}, UserId={}, IP={}", fileId, userId, clientIp);
        } catch (Exception e) {
            log.error("Audit log yazılarkən xəta baş verdi: {}", e.getMessage(), e);
        }
    }
}
