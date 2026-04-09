package com.jquiz.quizservice.feign;
import com.jquiz.quizservice.dto.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuestionClient {
    @GetMapping("/api/questions/quiz/{category}/{numQuestions}")
    ResponseEntity<List<Integer>> getQuestionsForQuiz(@PathVariable String category, @PathVariable int numQuestions);

    @PostMapping("/api/questions/quiz-questions")
    ResponseEntity<List<QuestionWrapper>> getQuestionsById(@RequestBody List<Integer> ids);

    @PostMapping("/api/questions/score")
    ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
}