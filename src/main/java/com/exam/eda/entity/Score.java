package com.exam.eda.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "scores", uniqueConstraints = {
    @UniqueConstraint(name = "uk_score_student_subject", columnNames = {"student_id", "subject_id"})
})
@Getter
@Setter
@NoArgsConstructor
public class Score {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false, foreignKey = @ForeignKey(name = "fk_score_student"))
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "subject_id", nullable = false, foreignKey = @ForeignKey(name = "fk_score_subject"))
    private Subject subject;

    @Column(name = "score1", nullable = false)
    private Double score1;

    @Column(name = "score2", nullable = false)
    private Double score2;

    @Transient
    public double getGrade() {
        double s1 = score1 == null ? 0.0 : score1;
        double s2 = score2 == null ? 0.0 : score2;
        return 0.3 * s1 + 0.7 * s2;
    }

    @Transient
    public String getLetterGrade() {
        double g = getGrade();
        if (g >= 8.0) return "A";
        if (g >= 6.0) return "B";
        if (g >= 4.0) return "D";
        return "F";
    }
}


