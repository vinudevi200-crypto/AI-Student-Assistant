package com.example.aistudentassistant.dto;
import jakarta.validation.constraints.*;
import java.util.Map;
public record QuizSubmission(@NotBlank String subject,@NotEmpty Map<Long,String> answers){}