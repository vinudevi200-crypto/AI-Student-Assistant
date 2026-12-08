package com.example.aistudentassistant.repository;
import com.example.aistudentassistant.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TaskRepository extends JpaRepository<Task,Long>{ long countByCompletedFalse(); }