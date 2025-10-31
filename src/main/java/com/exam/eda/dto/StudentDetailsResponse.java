package com.exam.eda.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDetailsResponse {
    private Long id;
    private String studentCode;
    private String fullName;
    private String address;
    private List<ScoreItem> scores;
}


