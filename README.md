# Quiz Application

A RESTful Quiz Application built with **Spring Boot** and **MySQL** that allows users to manage questions and create interactive quizzes with automatic scoring.

## 🚀 Features

### Question Management
- **Get All Questions**: Retrieve all questions from the database
- **Filter by Category**: Get questions filtered by specific categories
- **Add Questions**: Add new questions with multiple choice options
- **Delete Questions**: Remove questions from the database

### Quiz Management
- **Create Dynamic Quizzes**: Generate quizzes with a specified number of random questions from a chosen category
- **Retrieve Quiz Questions**: Get quiz questions without revealing correct answers
- **Submit & Score**: Submit quiz responses and receive automatic scoring

## 🛠️ Technology Stack

- **Framework**: Spring Boot 4.0.1
- **Language**: Java 17
- **Database**: MySQL
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Additional Libraries**:
  - Lombok (for reducing boilerplate code)
  - MySQL Connector

## 📋 Prerequisites

Before running this application, ensure you have:

- **Java 17** or higher installed
- **MySQL** database server running
- **Maven** (or use the included Maven wrapper)

## ⚙️ Setup & Installation

### 1. Clone the Repository
```bash
git clone <repository-url>
cd quizapp
```

### 2. Configure Database

Create a MySQL database:
```sql
CREATE DATABASE quizappdb;
```

Update the database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/quizappdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build the Application
```bash
./mvnw clean install
```

### 4. Run the Application
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### Question Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/question/allQuestions` | Get all questions |
| GET | `/api/question/category/{category}` | Get questions by category |
| POST | `/api/question/add` | Add a new question |
| DELETE | `/api/question/delete` | Delete a question |

#### Sample Question JSON
```json
{
  "questionTitle": "What is the capital of France?",
  "option1": "London",
  "option2": "Paris",
  "option3": "Berlin",
  "option4": "Madrid",
  "rightAnswers": "Paris",
  "difficultylevel": "Easy",
  "category": "Geography"
}
```

### Quiz Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/quiz/create?category={category}&numQ={number}&title={title}` | Create a new quiz |
| GET | `/quiz/get/{id}` | Get quiz questions by quiz ID |
| POST | `/quiz/submit/{id}` | Submit quiz responses and get score |

#### Create Quiz Example
```
POST /quiz/create?category=Geography&numQ=5&title=Geography Quiz
```

#### Submit Quiz Response JSON
```json
[
  {
    "id": 1,
    "response": "Paris"
  },
  {
    "id": 2,
    "response": "London"
  }
]
```

## 🗄️ Database Schema

### Question Table
```sql
CREATE TABLE question (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question_title VARCHAR(255),
    option1 VARCHAR(255),
    option2 VARCHAR(255),
    option3 VARCHAR(255),
    option4 VARCHAR(255),
    right_answers VARCHAR(255),
    difficultylevel VARCHAR(50),
    category VARCHAR(100)
);
```

### Quiz Table
```sql
CREATE TABLE quiz (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255)
);
```

The application uses a **Many-to-Many** relationship between Quiz and Question entities.

## 📁 Project Structure

```
quizapp/
├── src/
│   ├── main/
│   │   ├── java/com/javaspring/quizapp/
│   │   │   ├── controller/
│   │   │   │   ├── QuestionController.java
│   │   │   │   └── QuizController.java
│   │   │   ├── dao/
│   │   │   │   ├── QuestionDao.java
│   │   │   │   └── QuizDao.java
│   │   │   ├── entity/
│   │   │   │   ├── Question.java
│   │   │   │   ├── Quiz.java
│   │   │   │   ├── QuestionWrapper.java
│   │   │   │   └── Response.java
│   │   │   ├── service/
│   │   │   │   ├── QuestionService.java
│   │   │   │   └── QuizService.java
│   │   │   └── QuizappApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## 🧪 Testing

You can test the API endpoints using tools like:
- **Postman**
- **cURL**
- **Thunder Client** (VS Code extension)

### Example cURL Commands

**Add a Question:**
```bash
curl -X POST http://localhost:8080/api/question/add \
  -H "Content-Type: application/json" \
  -d '{
    "questionTitle": "What is 2+2?",
    "option1": "3",
    "option2": "4",
    "option3": "5",
    "option4": "6",
    "rightAnswers": "4",
    "difficultylevel": "Easy",
    "category": "Math"
  }'
```

**Get All Questions:**
```bash
curl http://localhost:8080/api/question/allQuestions
```

**Create a Quiz:**
```bash
curl -X POST "http://localhost:8080/quiz/create?category=Math&numQ=3&title=Math Quiz"
```

## 🔧 Configuration

Key configuration properties in `application.properties`:

```properties
# Application Name
spring.application.name=quizapp

# Database Configuration
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/quizappdb
spring.datasource.username=root
spring.datasource.password=

# JPA/Hibernate Configuration
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Server Port
server.port=8080
```

## 🎯 Key Features Explained

### Dynamic Quiz Generation
The application randomly selects questions from a specified category to create unique quiz instances.

### Question Wrapper
Quiz questions are returned as `QuestionWrapper` objects that hide the correct answers, ensuring quiz integrity.

### Automatic Scoring
When users submit their responses, the system automatically calculates and returns the score.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

Developed with ☕ using Spring Boot

## 📞 Support

For issues, questions, or contributions, please open an issue in the repository.

---

**Happy Quizzing! 🎓**
