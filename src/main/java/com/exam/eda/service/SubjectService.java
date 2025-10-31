package com.exam.eda.service;

import com.exam.eda.dto.TopStudentItem;
import com.exam.eda.dto.SubjectCreateRequest;
import com.exam.eda.repository.ScoreRepository;
import com.exam.eda.repository.SubjectRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final ScoreRepository scoreRepository;

    public SubjectService(SubjectRepository subjectRepository, ScoreRepository scoreRepository) {
        this.subjectRepository = subjectRepository;
        this.scoreRepository = scoreRepository;
    }

    @Transactional
    public com.exam.eda.entity.Subject createSubject(SubjectCreateRequest request) {
        com.exam.eda.entity.Subject subject = new com.exam.eda.entity.Subject();
        subject.setSubjectCode(request.getSubjectCode());
        subject.setSubjectName(request.getSubjectName());
        subject.setCredit(request.getCredit());
        return subjectRepository.save(subject);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "topStudentsBySubject", key = "#subjectId + ':' + #limit")
    public List<TopStudentItem> getTopStudentsBySubject(Long subjectId, int limit) {
        subjectRepository.findById(subjectId).orElseThrow(() -> new NoSuchElementException("Subject not found"));

        return scoreRepository.findTopBySubject(subjectId, PageRequest.of(0, limit))
                .stream()
                .map(p -> new TopStudentItem(
                        p.getStudentId(),
                        p.getStudentCode(),
                        p.getFullName(),
                        p.getAddress(),
                        p.getScore1(),
                        p.getScore2(),
                        p.getGrade(),
                        letterFromGrade(p.getGrade())
                ))
                .collect(Collectors.toList());
    }

    private String letterFromGrade(Double grade) {
        double g = grade == null ? 0.0 : grade;
        if (g >= 8.0) return "A";
        if (g >= 6.0) return "B";
        if (g >= 4.0) return "D";
        return "F";
    }
}


