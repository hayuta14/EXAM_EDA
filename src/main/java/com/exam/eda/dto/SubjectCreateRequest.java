package com.exam.eda.dto;

import lombok.Data;

@Data
public class SubjectCreateRequest {
    private String subjectCode;
    private String subjectName;
    private Integer credit;
}


