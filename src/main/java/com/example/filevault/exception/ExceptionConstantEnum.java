package com.example.filevault.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ExceptionConstantEnum {

    FILE_EMPTY("FV-4001", "Yüklədiyiniz fayl boşdur!", HttpStatus.BAD_REQUEST),
    UNSUPPORTED_FILE_TYPE("FV-4002", "İcazə verilməyən fayl formatı! Yalnız PDF, PNG və DOCX qəbul edilir.", HttpStatus.BAD_REQUEST),
    INVALID_FILE_NAME("FV-4003", "Fayl adı və ya uzantısı düzgün deyil!", HttpStatus.BAD_REQUEST),
    FILE_NOT_FOUND("FV-4004", "Fayl bazada tapılmadı!", HttpStatus.NOT_FOUND),
    FILE_NOT_FOUND_ON_DISK("FV-4005", "Fayl diskdə tapılmadı!", HttpStatus.NOT_FOUND),
    UNAUTHORIZED_FILE_ACCESS("FV-4003_FORBIDDEN", "Təhlükəsizlik xətası: Bu faylı yükləmək üçün icazəniz yoxdur!", HttpStatus.FORBIDDEN),
    FILE_STORAGE_FAILED("FV-5001", "Fayl saxlama qovluğu yaradıla bilmədi və ya fayl yazıla bilmədi!", HttpStatus.INTERNAL_SERVER_ERROR),
    ALGORITHM_NOT_FOUND("FV-5002", "Kriptoqrafik alqoritm tapılmadı!", HttpStatus.INTERNAL_SERVER_ERROR);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
}
