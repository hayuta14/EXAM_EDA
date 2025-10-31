package com.exam.eda.repository;

import com.exam.eda.entity.Score;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {

    @Query("SELECT sc FROM Score sc JOIN FETCH sc.subject WHERE sc.student.id = :studentId")
    List<Score> findWithSubjectByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT sc FROM Score sc WHERE sc.student.id = :studentId AND sc.subject.id = :subjectId")
    Score findByStudentIdAndSubjectId(@Param("studentId") Long studentId, @Param("subjectId") Long subjectId);

    interface TopStudentProjection {
        Long getStudentId();
        String getStudentCode();
        String getFullName();
        String getAddress();
        Double getScore1();
        Double getScore2();
        Double getGrade();
    }

    @Query(value = "SELECT st.student_id AS studentId, st.student_code AS studentCode, st.full_name AS fullName, st.address AS address, sc.score1 AS score1, sc.score2 AS score2, (0.3*sc.score1 + 0.7*sc.score2) AS grade " +
            "FROM scores sc JOIN students st ON st.student_id = sc.student_id " +
            "WHERE sc.subject_id = :subjectId " +
            "ORDER BY grade DESC",
            nativeQuery = true)
    List<TopStudentProjection> findTopBySubject(@Param("subjectId") Long subjectId, Pageable pageable);
}


