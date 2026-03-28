package com.employee.management.dto;

import lombok.Data;

@Data
public class ResponseMessageDto {

    private String message;

    public ResponseMessageDto(String msg) {
        this.message = msg;
    }
}
