package com.example.aistudentassistant.dto;
import jakarta.validation.constraints.*;
public record NoteRequest(@NotBlank @Size(max=160) String title,@NotBlank @Size(max=100) String subject,@NotBlank @Size(max=10000) String content){}