package com.example.aistudentassistant.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record TaskRequest(@NotBlank @Size(max=160) String title,@Size(max=1000) String description,LocalDate dueDate,@Pattern(regexp="LOW|MEDIUM|HIGH") String priority,boolean completed){}