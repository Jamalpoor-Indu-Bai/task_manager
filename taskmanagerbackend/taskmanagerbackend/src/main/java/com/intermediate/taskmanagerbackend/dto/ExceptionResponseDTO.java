package com.intermediate.taskmanagerbackend.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ExceptionResponseDTO {
    private String apiPath;
    private int statusCode;
    private String errorMessage;
    private LocalDateTime errorTime;
}
