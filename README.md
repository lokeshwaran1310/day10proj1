# 🐞 Issue Tracker Application (Spring Boot + PostgreSQL)

A full-stack backend Java application for tracking issues (bugs) within projects. This Spring Boot-based system provides RESTful APIs to manage **Users**, **Projects**, and **Bugs** with role-based responsibilities.

## 🔧 Features

- 👤 **User Management**
  - Create, read, update, delete (CRUD) operations for users
  - Fetch users by ID or username
- 📁 **Project Management**
  - CRUD operations for projects
  - Fetch project details by name or ID
  - Get project bug count and list all project names
- 🐞 **Bug Management**
  - Retrieve bugs by status, project, or assigned user
  - Count unresolved bugs assigned to a user
  - Get total bugs by project ID

## 🛠️ Tech Stack

| Layer         | Technology                      |
|---------------|----------------------------------|
| Backend       | Java 21, Spring Boot 3.5.4       |
| ORM           | Spring Data JPA                  |
| Database      | PostgreSQL                       |
| API Interface | RESTful Web Services (Spring MVC)|
| Tools         | Maven, Postman, Git              |

---

## 📁 Folder Structure

```
issueTrackerOrm/
│
├── controller/             # REST controllers for API endpoints
├── domain/                 # JPA entity classes (User, Project, Bug)
├── repository/             # JPA repositories (interface to DB)
├── service/                # Business logic (impl classes)
├── resources/
│   ├── application.properties
│   └── data.sql            # Optional: Seed data
└── IssueTrackerOrmApplication.java
```

---

## 🚀 How to Run

1. **Clone the repo**
   ```bash
   git clone https://github.com/lokeshwaran1310/day10proj1.git
   cd day10proj1
   ```

2. **Setup PostgreSQL DB**
   - Create a database (e.g., `issuetracker`)
   - Update `application.properties`:
     ```properties
     spring.datasource.url=jdbc:postgresql://localhost:5432/issuetracker
     spring.datasource.username=your_username
     spring.datasource.password=your_password
     spring.jpa.hibernate.ddl-auto=update
     ```

3. **Build and run the application**
   ```bash
   mvn spring-boot:run
   ```

---

## 📡 API Endpoints Summary

### 🔹 UserController

| Method | Endpoint                      | Description                   |
|--------|-------------------------------|-------------------------------|
| GET    | `/users/user/id/{id}`         | Get user by ID                |
| GET    | `/users/user/username/{name}` | Get user by username          |
| POST   | `/users/create`               | Create a new user             |
| PUT    | `/users/update/{id}`          | Update existing user          |
| DELETE | `/users/delete/{id}`          | Delete user                   |
| GET    | `/users/all`                  | List all users                |

---

### 🔹 ProjectController

| Method | Endpoint                           | Description                   |
|--------|------------------------------------|-------------------------------|
| GET    | `/api/projects/all`                | List all projects             |
| POST   | `/api/projects/create`             | Create a project              |
| GET    | `/api/projects/find/id/{id}`       | Get project by ID             |
| GET    | `/api/projects/find/name/{name}`   | Get project by name           |
| DELETE | `/api/projects/delete/{id}`        | Delete a project              |
| GET    | `/api/projects/bugcount/{id}`      | Get total bugs in project     |
| GET    | `/api/projects/all/names`          | Get all project names         |

---

### 🔹 BugController

| Method | Endpoint                                | Description                          |
|--------|-----------------------------------------|--------------------------------------|
| GET    | `/api/bugs`                             | List all bugs                        |
| GET    | `/api/bugs/status/{status}`             | Find bugs by status                  |
| GET    | `/api/bugs/project/{project_id}`        | Find bugs by project ID              |
| GET    | `/api/bugs/assigned-to/{user_id}`       | Bugs assigned to a specific user     |
| GET    | `/api/bugs/unresolved/user/{user_id}`   | Unresolved bugs for a user           |
| GET    | `/api/bugs/count/project/{project_id}`  | Bug count in a project               |

---

## 👨‍💻 Developer

- **Lokeshwaran M**  

---

## 📃 License

This project is licensed under the MIT License.  
Feel free to use and modify for personal or academic use.
