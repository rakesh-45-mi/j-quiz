# 🧠 J-Quiz – Microservice-based Quiz Platform

A distributed quiz platform offering category-based challenges to improve programming and analytical skills.

## Architecture
```
Client → API Gateway (8080)
           ├── Eureka Server (8761)
           ├── Question Service (8081) – Question bank management
           └── Quiz Service (8082) – Quiz creation & scoring (uses Feign to call Question Service)
```

## Services
| Service | Port | Description |
|---------|------|-------------|
| Eureka Server | 8761 | Service registry |
| API Gateway | 8080 | Central routing |
| Question Service | 8081 | CRUD for questions by category |
| Quiz Service | 8082 | Create quizzes, get questions, calculate scores |

## Tech Stack
- Java 17, Spring Boot 3.2, Spring Cloud 2023
- Netflix Eureka (service discovery)
- OpenFeign (inter-service REST calls)
- MySQL, Hibernate

## API Endpoints (via Gateway)
### Questions
- `GET  /api/questions` – All questions
- `GET  /api/questions/category/{cat}` – By category (Java, Python, SQL, etc.)
- `POST /api/questions` – Add question

### Quiz
- `POST /api/quiz/create` – Create quiz (`{"title":"Java Quiz","category":"Java","numQuestions":10}`)
- `GET  /api/quiz` – List all quizzes
- `GET  /api/quiz/{id}/questions` – Get quiz questions (no answers shown)
- `POST /api/quiz/{id}/submit` – Submit answers → returns score

## Running
1. Start MySQL
2. Launch in order:
   ```bash
   cd eureka-server && mvn spring-boot:run
   cd api-gateway && mvn spring-boot:run
   cd question-service && mvn spring-boot:run
   cd quiz-service && mvn spring-boot:run
   ```

## Sample Question Payload
```json
{
  "questionTitle": "Which keyword is used to inherit a class in Java?",
  "option1": "implements",
  "option2": "extends",
  "option3": "inherits",
  "option4": "super",
  "rightAnswer": "extends",
  "difficultyLevel": "Easy",
  "category": "Java"
}
```
