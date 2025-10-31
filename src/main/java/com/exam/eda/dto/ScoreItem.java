package com.exam.eda.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScoreItem {
    private Long subjectId;
    private String subjectCode;
    private String subjectName;
    private Integer credit;
    private Double score1;
    private Double score2;
    private Double grade;
    private String letter;
}


