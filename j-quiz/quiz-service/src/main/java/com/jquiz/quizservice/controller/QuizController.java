package com.jquiz.quizservice.controller;
import com.jquiz.quizservice.dto.*;
import com.jquiz.quizservice.model.Quiz;
import com.jquiz.quizservice.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/quiz") @RequiredArgsConstructor
public class QuizController {
    private final QuizService svc;
    @PostMapping("/create")                         public ResponseEntity<String> create(@RequestBody CreateQuizRequest req)             { return svc.createQuiz(req); }
    @GetMapping                                     public ResponseEntity<List<Quiz>> all()                                             { return svc.getAllQuizzes(); }
    @GetMapping("/{id}/questions")                  public ResponseEntity<List<QuestionWrapper>> questions(@PathVariable Integer id)     { return svc.getQuizQuestions(id); }
    @PostMapping("/{id}/submit")                    public ResponseEntity<Integer> submit(@PathVariable Integer id, @RequestBody List<Response> r) { return svc.submitQuiz(id, r); }
}