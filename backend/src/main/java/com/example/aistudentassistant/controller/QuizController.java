package com.example.aistudentassistant.controller;
import com.example.aistudentassistant.dto.*;
import com.example.aistudentassistant.entity.*;
import com.example.aistudentassistant.repository.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/quizzes")
public class QuizController {private final QuizQuestionRepository questions;private final QuizAttemptRepository attempts;public QuizController(QuizQuestionRepository q,QuizAttemptRepository a){questions=q;attempts=a;}
 @GetMapping("/subjects") public List<String> subjects(){return questions.findAll().stream().map(QuizQuestion::getSubject).distinct().sorted().toList();}
 @GetMapping("/questions") public List<QuizQuestionResponse> get(@RequestParam String subject){return questions.findBySubjectIgnoreCase(subject).stream().limit(10).map(q->new QuizQuestionResponse(q.getId(),q.getSubject(),q.getQuestionText(),List.of(q.getOptionA(),q.getOptionB(),q.getOptionC(),q.getOptionD()))).toList();}
 @PostMapping("/submit") public QuizResult submit(@Valid @RequestBody QuizSubmission submission){List<QuizQuestion> quiz=questions.findBySubjectIgnoreCase(submission.subject());List<QuizResult.AnswerReview> reviews=new ArrayList<>();int correct=0;for(QuizQuestion q:quiz){String selected=submission.answers().getOrDefault(q.getId(),"").toUpperCase();boolean ok=selected.equals(q.getCorrectOption());if(ok)correct++;reviews.add(new QuizResult.AnswerReview(q.getId(),selected,q.getCorrectOption(),q.getExplanation(),ok));}int total=quiz.size();double pct=total==0?0:(correct*100.0/total);QuizAttempt attempt=new QuizAttempt();attempt.setSubject(submission.subject());attempt.setTotalQuestions(total);attempt.setCorrectAnswers(correct);attempt.setScore(pct);attempts.save(attempt);return new QuizResult(submission.subject(),total,correct,total-correct,pct,reviews);}
 @GetMapping("/attempts") public List<QuizAttempt> attempts(){return attempts.findAll();}
}