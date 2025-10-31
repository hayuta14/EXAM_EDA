package com.exam.eda.controller;

import com.exam.eda.dto.TopStudentItem;
import com.exam.eda.dto.SubjectCreateRequest;
import com.exam.eda.service.SubjectService;
import com.exam.eda.entity.Subject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping
    public ResponseEntity<Subject> createSubject(@RequestBody SubjectCreateRequest request) {
        return ResponseEntity.ok(subjectService.createSubject(request));
    }

    // 3. Top 5 sinh viên có điểm số cao nhất theo môn
    @GetMapping("/{subjectId}/top")
    public ResponseEntity<List<TopStudentItem>> getTopStudents(
            @PathVariable("subjectId") Long subjectId,
            @RequestParam(name = "limit", defaultValue = "5") int limit
    ) {
        return ResponseEntity.ok(subjectService.getTopStudentsBySubject(subjectId, limit));
    }
}


