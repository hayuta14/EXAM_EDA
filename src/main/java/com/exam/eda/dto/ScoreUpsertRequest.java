package com.exam.eda.dto;

import lombok.Data;

@Data
public class ScoreUpsertRequest {
    private Long subjectId;
    private Double score1;
    private Double score2;
}


