package com.project.repair.desk.dto.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ErrorResponseDto {

    LocalDateTime timeStamp;
    int status;
    String error;
    String message;
    String path;
    Map<String, String> fieldErrors;
}
