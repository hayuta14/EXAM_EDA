package com.exam.eda.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentResponse {
    private Long id;
    private String studentCode;
    private String fullName;
    private String address;
}


