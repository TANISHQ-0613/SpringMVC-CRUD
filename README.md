# Spring MVC CRUD Application

A simple **Student Management REST API** built using Java and Spring MVC. This project demonstrates the implementation of CRUD (Create, Read, Update, Delete) operations using a layered architecture.

##  Features

- Create a new student
- Retrieve all students
- Retrieve a student by ID
- Update existing student details
- Delete a student by ID
- RESTful API development using Spring MVC
- In-memory data storage using Java HashMap

## ️ Technologies Used

- **Java** – Programming language
- **Spring MVC** – Web framework
- **Apache Tomcat** – Embedded servlet container
- **Maven** – Project and dependency management
- **Postman** – API testing
- **HashMap** – In-memory data storage

## 📁 Project Structure

```text
SpringMvc/
│
├── src/
│   └── main/
│       └── java/
│           └── in/springMv/
│               ├── Main.java
│               ├── config/
│               │   └── webConfig.java
│               ├── controller/
│               │   └── StudentController.java
│               ├── entity/
│               │   └── Student.java
│               ├── repository/
│               │   └── StudentRepository.java
│               └── service/
│                   └── StudentService.java
│
├── pom.xml
├── .gitignore
└── README.md
```

## 🔗 API Endpoints

Base URL: `http://localhost:8080`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Create a student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| PUT | `/students/{id}` | Update student |
| DELETE | `/students/{id}` | Delete student |

## 📩 Sample API Requests

### 1. Create Student

**POST** `/students`

Request Body:

```json
{
  "id": 1,
  "name": "Rahul",
  "email": "rahul@gmail.com"
}
```

### 2. Get All Students

**GET** `/students`

### 3. Get Student By ID

**GET** `/students/1`

### 4. Update Student

**PUT** `/students/1`

Request Body:

```json
{
  "name": "Amit",
  "email": "amit@gmail.com"
}
```

### 5. Delete Student

**DELETE** `/students/1`

## ⚙️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/TANISHQ-0613/SpringMVC-CRUD.git
```

2. Open the project in IntelliJ IDEA.

3. Make sure Java and Maven are installed.

4. Wait for Maven to download the project dependencies.

5. Run the `Main.java` class.

6. Test the API endpoints using Postman.

## Concepts Practiced

- Spring MVC architecture
- Dependency Injection
- Inversion of Control (IoC)
- REST API development
- Controller-Service-Repository architecture
- HTTP methods and status codes
- Java Collections Framework
- HashMap operations
- Maven project management

## ⚠️ Current Limitations

- Data is stored in an in-memory HashMap.
- All student records are lost when the application restarts.
- No database integration yet.
- No authentication or authorization implemented.

##  Author

**Tanishq**

GitHub: [TANISHQ-0613](https://github.com/TANISHQ-0613)

---

⭐ If you find this project useful, consider giving it a star!