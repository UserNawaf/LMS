package com.example.learningmanagementsystem.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Exam {

    @NotEmpty(message = "id should not be empty")
    @Size(min = 2, message = "id should be at least 2 characters")
    private String id;

    @NotEmpty(message = "title should not be empty")
    @Size(min = 4, message = "title should be at least 4 characters")
    private String title;

    @NotEmpty(message = "course name should not be empty")
    private String courseName;

    @NotNull(message = "total marks should not be null")
    @Positive(message = "total marks should be positive")
    private Integer totalMarks;

    @NotNull(message = "passing marks should not be null")
    @Positive(message = "passing marks should be positive")
    private Integer passingMarks;

    @NotNull(message = "duration should not be null")
    @Min(value = 10, message = "duration should be at least 10 minutes")
    @Max(value = 240, message = "duration should be at most 240 minutes")
    private Integer durationMinutes;

    @NotEmpty(message = "status should not be empty")
    @Pattern(regexp = "^(draft|published|closed)$", message = "status must be draft, published or closed")
    private String status;

    @NotNull(message = "exam date should not be null")
    @FutureOrPresent(message = "exam date should be today or in the future")
    private LocalDate examDate;
}