package com.example.aistudentassistant.dto;
import jakarta.validation.constraints.*;
import java.time.*;
public record StudyPlanRequest(@NotBlank @Size(max=160) String title,@NotBlank @Size(max=100) String subject,@NotNull LocalDate studyDate,@NotNull LocalTime startTime,@NotNull LocalTime endTime,@Size(max=20) String status,@Size(max=1000) String description){}