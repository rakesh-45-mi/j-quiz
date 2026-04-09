package com.jquiz.questionservice.controller;
import com.jquiz.questionservice.dto.*;
import com.jquiz.questionservice.model.Question;
import com.jquiz.questionservice.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/questions") @RequiredArgsConstructor
public class QuestionController {
    private final QuestionService svc;
    @GetMapping                        public ResponseEntity<List<Question>> all()                               { return svc.getAll(); }
    @GetMapping("/category/{cat}")     public ResponseEntity<List<Question>> byCat(@PathVariable String cat)    { return svc.byCategory(cat); }
    @PostMapping                       public ResponseEntity<String> add(@RequestBody Question q)               { return svc.add(q); }
    @GetMapping("/quiz/{cat}/{num}")    public ResponseEntity<List<Integer>> forQuiz(@PathVariable String cat, @PathVariable int num) { return svc.getQuestionsForQuiz(cat, num); }
    @PostMapping("/quiz-questions")    public ResponseEntity<List<QuestionWrapper>> byIds(@RequestBody List<Integer> ids) { return svc.getQuestionsById(ids); }
    @PostMapping("/score")             public ResponseEntity<Integer> score(@RequestBody List<Response> responses) { return svc.getScore(responses); }
}