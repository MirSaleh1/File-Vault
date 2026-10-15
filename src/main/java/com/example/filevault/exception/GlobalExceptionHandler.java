package com.example.filevault.exception;

import com.example.filevault.model.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.io.IOException;
import java.net.MalformedURLException;
import java.security.NoSuchAlgorithmException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MyBusinessException.class)
    public ResponseEntity<ExceptionResponse> handleMyBusinessException(MyBusinessException ex) {
        ExceptionConstantEnum constant = ex.getExceptionConstantEnum();
        ExceptionResponse response = ExceptionResponse.of(
                constant.getCode(),
                ex.getMessage(),
                constant.getHttpStatus().value()
        );
        return new ResponseEntity<>(response, constant.getHttpStatus());
    }

    @ExceptionHandler(IOException.class)
    public ResponseEntity<ExceptionResponse> handleIOException(IOException ex) {
        ExceptionConstantEnum constant = ExceptionConstantEnum.FILE_STORAGE_FAILED;
        ExceptionResponse response = ExceptionResponse.of(
                constant.getCode(),
                constant.getMessage(),
                constant.getHttpStatus().value()
        );
        return new ResponseEntity<>(response, constant.getHttpStatus());
    }

    @ExceptionHandler(MalformedURLException.class)
    public ResponseEntity<ExceptionResponse> handleMalformedURLException(MalformedURLException ex) {
        ExceptionConstantEnum constant = ExceptionConstantEnum.FILE_NOT_FOUND_ON_DISK;
        ExceptionResponse response = ExceptionResponse.of(
                constant.getCode(),
                constant.getMessage(),
                constant.getHttpStatus().value()
        );
        return new ResponseEntity<>(response, constant.getHttpStatus());
    }

    @ExceptionHandler(NoSuchAlgorithmException.class)
    public ResponseEntity<ExceptionResponse> handleNoSuchAlgorithmException(NoSuchAlgorithmException ex) {
        ExceptionConstantEnum constant = ExceptionConstantEnum.ALGORITHM_NOT_FOUND;
        ExceptionResponse response = ExceptionResponse.of(
                constant.getCode(),
                constant.getMessage(),
                constant.getHttpStatus().value()
        );
        return new ResponseEntity<>(response, constant.getHttpStatus());
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ExceptionResponse> handleMaxSizeException(MaxUploadSizeExceededException ex) {
        ExceptionResponse response = ExceptionResponse.of(
                "FV-4013",
                "Yüklənən fayl icazə verilən maksimum həddi (10MB) aşır!",
                HttpStatus.PAYLOAD_TOO_LARGE.value()
        );
        return new ResponseEntity<>(response, HttpStatus.PAYLOAD_TOO_LARGE);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGeneralException(Exception ex) {
        ExceptionResponse response = ExceptionResponse.of(
                "FV-5000",
                "Gözlənilməz server xətası baş verdi: " + ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
