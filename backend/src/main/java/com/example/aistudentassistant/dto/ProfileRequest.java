package com.example.aistudentassistant.dto;
import jakarta.validation.constraints.*;
public record ProfileRequest(@NotBlank @Size(max=120) String name,@Email @Size(max=180) String email,@Size(max=160) String course,@Size(max=40) String yearOfStudy){}