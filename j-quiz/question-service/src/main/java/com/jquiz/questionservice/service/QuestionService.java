package com.jquiz.questionservice.service;
import com.jquiz.questionservice.dto.*;
import com.jquiz.questionservice.model.Question;
import com.jquiz.questionservice.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepository repo;

    public ResponseEntity<List<Question>> getAll() { return ResponseEntity.ok(repo.findAll()); }
    public ResponseEntity<List<Question>> byCategory(String cat) { return ResponseEntity.ok(repo.findByCategory(cat)); }
    public ResponseEntity<String> add(Question q) { repo.save(q); return ResponseEntity.ok("Question added successfully"); }
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, int num) {
        return ResponseEntity.ok(repo.findRandomByCategory(category, num).stream().map(Question::getId).collect(Collectors.toList()));
    }
    public ResponseEntity<List<QuestionWrapper>> getQuestionsById(List<Integer> ids) {
        return ResponseEntity.ok(ids.stream().map(id -> {
            Question q = repo.findById(id).orElseThrow();
            return new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
        }).collect(Collectors.toList()));
    }
    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int score = 0;
        for (Response r : responses) {
            Question q = repo.findById(r.getId()).orElseThrow();
            if (q.getRightAnswer().equalsIgnoreCase(r.getResponse())) score++;
        }
        return ResponseEntity.ok(score);
    }
}