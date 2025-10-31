package com.exam.eda.controller;

import com.exam.eda.dto.StudentCreateRequest;
import com.exam.eda.dto.StudentDetailsResponse;
import com.exam.eda.dto.StudentResponse;
import com.exam.eda.dto.ScoreUpsertRequest;
import com.exam.eda.entity.Student;
import com.exam.eda.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/students", "/api/students/"})
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1. Lưu mới 1 học sinh
    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@RequestBody @Validated StudentCreateRequest request) {
        Student created = studentService.createStudent(request);
        return ResponseEntity.ok(new StudentResponse(
                created.getId(),
                created.getStudentCode(),
                created.getFullName(),
                created.getAddress()
        ));
    }

    // 2. Xem thông tin sinh viên + điểm số
    @GetMapping({"/{id}"})
    public ResponseEntity<StudentDetailsResponse> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentDetails(id));
    }

    // 4. Nhập/ cập nhật điểm cho sinh viên theo môn học
    @PostMapping({"/scores/{studentId}"})
    public ResponseEntity<Void> upsertScore(
            @PathVariable Long studentId,
            @RequestBody @Validated ScoreUpsertRequest request) {
        studentService.upsertScore(studentId, request);
        return ResponseEntity.ok().build();
    }
}


