package com.exam.eda.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TopStudentItem {
    private Long studentId;
    private String studentCode;
    private String fullName;
    private String address;
    private Double score1;
    private Double score2;
    private Double grade;
    private String letter;
}


