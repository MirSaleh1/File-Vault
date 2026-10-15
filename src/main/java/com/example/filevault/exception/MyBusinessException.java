package com.example.filevault.exception;

import lombok.Getter;

@Getter
public class MyBusinessException extends RuntimeException {

    private final ExceptionConstantEnum exceptionConstantEnum;

    public MyBusinessException(ExceptionConstantEnum exceptionConstantEnum) {
        super(exceptionConstantEnum.getMessage());
        this.exceptionConstantEnum = exceptionConstantEnum;
    }

    public MyBusinessException(ExceptionConstantEnum exceptionConstantEnum, String customMessage) {
        super(customMessage);
        this.exceptionConstantEnum = exceptionConstantEnum;
    }
}
