package com.example.aistudentassistant.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error(ex.getMessage()));}
 @ExceptionHandler(IllegalArgumentException.class)
 public ResponseEntity<Map<String,Object>> business(IllegalArgumentException ex){return ResponseEntity.badRequest().body(error(ex.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,Object>> invalid(MethodArgumentNotValidException ex){Map<String,String> fields=new LinkedHashMap<>();ex.getBindingResult().getFieldErrors().forEach(e->fields.put(e.getField(),e.getDefaultMessage()));Map<String,Object> body=error("Validation failed");body.put("fields",fields);return ResponseEntity.badRequest().body(body);}
 private Map<String,Object> error(String message){Map<String,Object> body=new LinkedHashMap<>();body.put("status","error");body.put("message",message);return body;}
}