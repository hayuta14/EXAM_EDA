package com.exam.eda.service;

import com.exam.eda.dto.ScoreItem;
import com.exam.eda.dto.StudentCreateRequest;
import com.exam.eda.dto.ScoreUpsertRequest;
import com.exam.eda.dto.StudentDetailsResponse;
import com.exam.eda.entity.Score;
import com.exam.eda.entity.Student;
import com.exam.eda.entity.Subject;
import com.exam.eda.repository.ScoreRepository;
import com.exam.eda.repository.StudentRepository;
import com.exam.eda.repository.SubjectRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final ScoreRepository scoreRepository;
    private final SubjectRepository subjectRepository;

    public StudentService(StudentRepository studentRepository, ScoreRepository scoreRepository, SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.scoreRepository = scoreRepository;
        this.subjectRepository = subjectRepository;
    }

    @Transactional
    @CacheEvict(value = {"studentDetails"}, allEntries = true)
    public Student createStudent(StudentCreateRequest request) {
        Student student = new Student();
        student.setStudentCode(request.getStudentCode());
        student.setFullName(request.getFullName());
        student.setAddress(request.getAddress());
        return studentRepository.save(student);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "studentDetails", key = "#studentId")
    public StudentDetailsResponse getStudentDetails(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new NoSuchElementException("Student not found"));

        List<Score> scores = scoreRepository.findWithSubjectByStudentId(studentId);

        List<ScoreItem> items = scores.stream().map(sc -> new ScoreItem(
                sc.getSubject().getId(),
                sc.getSubject().getSubjectCode(),
                sc.getSubject().getSubjectName(),
                sc.getSubject().getCredit(),
                sc.getScore1(),
                sc.getScore2(),
                sc.getGrade(),
                sc.getLetterGrade()
        )).collect(Collectors.toList());

        return new StudentDetailsResponse(
                student.getId(),
                student.getStudentCode(),
                student.getFullName(),
                student.getAddress(),
                items
        );
    }

    @Transactional
    @CacheEvict(value = {"studentDetails", "topStudentsBySubject"}, allEntries = true)
    public void upsertScore(Long studentId, ScoreUpsertRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new NoSuchElementException("Student not found"));
        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new NoSuchElementException("Subject not found"));

        Score score = scoreRepository.findByStudentIdAndSubjectId(student.getId(), subject.getId());
        if (score == null) {
            score = new Score();
            score.setStudent(student);
            score.setSubject(subject);
        }
        score.setScore1(request.getScore1());
        score.setScore2(request.getScore2());
        scoreRepository.save(score);
    }
}


