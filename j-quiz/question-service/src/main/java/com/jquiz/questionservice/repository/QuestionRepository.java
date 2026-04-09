package com.jquiz.questionservice.repository;
import com.jquiz.questionservice.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface QuestionRepository extends JpaRepository<Question,Integer> {
    List<Question> findByCategory(String category);
    List<Question> findByDifficultyLevel(String level);
    @Query(value="SELECT * FROM questions WHERE category=:cat ORDER BY RAND() LIMIT :num", nativeQuery=true)
    List<Question> findRandomByCategory(@Param("cat") String category, @Param("num") int num);
}