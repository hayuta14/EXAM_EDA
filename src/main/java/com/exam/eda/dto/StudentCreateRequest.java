package com.exam.eda.dto;

import lombok.Data;

@Data
public class StudentCreateRequest {
    private String studentCode;
    private String fullName;
    private String address;
}


