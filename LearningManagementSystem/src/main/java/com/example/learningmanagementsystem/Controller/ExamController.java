package com.example.learningmanagementsystem.Controller;


import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Exam;
import com.example.learningmanagementsystem.Service.ExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/exam")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;

    // ---------- CRUD ----------

    @GetMapping("/get")
    public ResponseEntity<?> getExams() {
        return ResponseEntity.status(200).body(examService.getExams());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addExam(@RequestBody @Valid Exam exam, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        examService.addExam(exam);
        return ResponseEntity.status(200).body(new ApiResponse("exam added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateExam(@PathVariable String id, @RequestBody @Valid Exam exam, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if (examService.updateExam(id, exam)) {
            return ResponseEntity.status(200).body(new ApiResponse("exam updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("exam not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteExam(@PathVariable String id) {
        if (examService.deleteExam(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("exam deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("exam not found"));
    }

    // ---------- Logic endpoints ----------

    @GetMapping("/get-by-course/{courseName}")
    public ResponseEntity<?> getByCourse(@PathVariable String courseName) {
        ArrayList<Exam> result = examService.getByCourse(courseName);
        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("no exams for this course"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishExam(@PathVariable String id) {
        if (examService.publishExam(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("exam published"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("exam not found"));
    }

    @PutMapping("/close/{id}")
    public ResponseEntity<?> closeExam(@PathVariable String id) {
        if (examService.closeExam(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("exam closed"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("exam not found"));
    }

    @GetMapping("/check-result/{id}/{score}")
    public ResponseEntity<?> checkResult(@PathVariable String id, @PathVariable int score) {
        String result = examService.checkResult(id, score);
        if (result == null) {
            return ResponseEntity.status(400).body(new ApiResponse("exam not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("result: " + result));
    }
}