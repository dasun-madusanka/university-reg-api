# University Course Registration System

A Spring Boot 3.x REST API for managing university course registrations, enrollments, assignments, submissions, exam results, and timetables using an in-memory H2 database.

---

## Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Actors & Roles](#actors--roles)
- [Functional Requirements](#functional-requirements)
- [Domain Entities](#domain-entities)
- [Entity Relationships](#entity-relationships)
- [API Endpoints](#api-endpoints)
- [Getting Started](#getting-started)
- [H2 Console](#h2-console)
- [Sample Data](#sample-data)

---

## Overview

The University Course Registration System is a backend application designed to handle the full lifecycle of academic course management at a university. It supports student registration, professor course assignments, department management, course section scheduling, assignment tracking, submission grading, exam result recording, and timetable management.

The system is built as a RESTful API with Spring Boot, using an H2 in-memory database for zero-configuration development and testing.

---

## Tech Stack

| Technology              | Version  | Purpose                          |
|-------------------------|----------|----------------------------------|
| Spring Boot             | 3.2.5    | Application framework            |
| Spring Data JPA         | (managed)| Data access layer                |
| Jakarta Persistence API | (managed)| ORM annotations and mapping      |
| H2 Database             | (managed)| In-memory relational database    |
| Lombok                  | (managed)| Boilerplate reduction            |
| Maven                   | 3.x      | Build and dependency management  |
| Java                    | 17       | Runtime                          |

---

## Actors & Roles

The system is designed around four primary actor types, each with a distinct role and set of responsibilities.

### 1. Student
Students are the primary consumers of courses. They register for course sections, submit assignments, sit exams, and receive grades. Each student has a unique student number, a GPA that is updated over time, and a record of all their enrollments.

**Typical actions:**
- View available courses and sections for the current semester
- Enroll in or drop course sections
- Submit assignments before the due date
- View their own grades, exam results, and timetable
- Track their GPA and academic standing

### 2. Professor
Professors are the academic staff responsible for delivering courses. Each professor is assigned to courses they teach, and they manage the academic content within those sections — including assignments, grading, and exam recording.

**Typical actions:**
- View the list of students enrolled in their course sections
- Create and manage assignments for each section
- Grade student submissions and provide feedback
- Record exam results for enrolled students
- Update their office location and research details

### 3. Registrar
The Registrar is the administrative actor responsible for managing enrollment processes. They oversee course offerings, ensure enrollment rules are enforced (e.g. maximum capacity), and maintain academic records.

**Typical actions:**
- Open and close enrollment periods for each semester
- Enforce maximum enrollment limits per course section
- Process add/drop requests from students
- Generate enrollment reports per course or student
- Assign or update academic grades on behalf of the institution
- Manage timetable allocations and room assignments

### 4. Admin (System Administrator)
The Admin manages the master data of the system — the structural configuration that all other actors depend on. They do not handle individual student records but are responsible for maintaining the integrity of the academic catalogue.

**Typical actions:**
- Create, update, and delete Departments
- Add and manage Professors and their staff records
- Define Courses, including credits, descriptions, and maximum enrollment
- Create Course Sections for each semester and academic year
- Manage Timetable entries for course sections
- Maintain system-wide configuration

---

## Functional Requirements

### Student Management
- Register a new student with a unique student number and email
- Search for students by name, enrollment year, or GPA threshold
- Update student academic details including GPA

### Professor Management
- Register professors with unique staff numbers and email addresses
- Associate professors with the courses they teach
- Search professors by research area or name

### Department Management
- Create academic departments with a unique code and faculty assignment
- Associate multiple courses with a department
- Cascade-delete all department courses when a department is removed

### Course Catalogue
- Define courses with unique course codes, credit hours, descriptions, and a maximum enrollment cap
- Associate each course with a department and an assigned professor
- Search courses by department, professor, or title

### Course Sections
- Create multiple sections of the same course for different semesters or academic years
- Assign rooms and schedules to each section
- Allow different professors to teach different sections (via course reassignment)

### Enrollment
- Enroll a student in a specific course section with an enrollment date
- Track enrollment status (e.g. ACTIVE, DROPPED, COMPLETED, WAITLISTED)
- Record final grades once the course concludes
- Prevent duplicate enrollments via existence checks

### Assignments
- Create assignments for specific course sections with due dates and maximum scores
- Search for upcoming or past-due assignments by date

### Submissions
- Allow students to submit assignment responses with content and a timestamp
- Record scores and professor feedback on each submission
- Look up all submissions for a given student or assignment

### Exam Results
- Record exam results tied to a student's enrollment (e.g. Midterm, Final, Quiz)
- Store exam dates, scores, types, and remarks
- Query results by enrollment or date range

### Timetable
- Assign weekly time slots (day, start time, end time, room) to course sections
- Look up timetable entries by day of week or section
- Support multiple entries per section (e.g. Mon + Wed lectures)

---

## Domain Entities

| Entity         | Table              | Description                                                        |
|----------------|--------------------|--------------------------------------------------------------------|
| Student        | students           | A registered university student                                    |
| Professor      | professors         | An academic staff member who teaches courses                       |
| Department     | departments        | An academic department that owns courses                           |
| Course         | courses            | An academic course offered by a department                         |
| CourseSection  | course_sections    | A specific semester/year instance of a course                      |
| Enrollment     | enrollments        | A student's enrolment in a specific course section                 |
| Assignment     | assignments        | An assessment task within a course section                         |
| Submission     | submissions        | A student's response to an assignment                              |
| ExamResult     | exam_results       | A student's result for a specific exam within an enrollment        |
| Timetable      | timetables         | A scheduled time slot for a course section                         |

---

## Entity Relationships

```
Department  ──< Course >── Professor
                  │
              CourseSection
             /      |      \
      Enrollment  Assignment  Timetable
          │           │
      ExamResult   Submission ── Student
```

Detailed cascade strategy:

- `Department` → `Course`: OneToMany, CASCADE ALL, orphanRemoval = true
- `CourseSection` → `Course`: ManyToOne, CASCADE ALL
- `Assignment` → `CourseSection`: ManyToOne, CASCADE ALL
- `Submission` → `Assignment`: ManyToOne, CASCADE ALL
- `ExamResult` → `Enrollment`: ManyToOne, CASCADE ALL
- `Timetable` → `CourseSection`: ManyToOne, CASCADE ALL
- `Enrollment` → `Student`: ManyToOne, no cascade
- `Enrollment` → `CourseSection`: ManyToOne, no cascade
- `Submission` → `Student`: ManyToOne, no cascade
- `Course` → `Professor`: ManyToOne, no cascade

---

## API Endpoints

All endpoints are prefixed with `/api`. Full CRUD is available for each entity.

### Students — `/api/students`
| Method | Path                                  | Description                        |
|--------|---------------------------------------|------------------------------------|
| GET    | /api/students                         | List all students                  |
| GET    | /api/students/{id}                    | Get student by ID                  |
| POST   | /api/students                         | Create a new student               |
| PUT    | /api/students/{id}                    | Update student                     |
| DELETE | /api/students/{id}                    | Delete student                     |
| GET    | /api/students/search?name=...         | Search students by name            |
| GET    | /api/students/enrollment-year/{year}  | Get students by enrollment year    |

### Professors — `/api/professors`
| Method | Path                    | Description                |
|--------|-------------------------|----------------------------|
| GET    | /api/professors         | List all professors        |
| GET    | /api/professors/{id}    | Get professor by ID        |
| POST   | /api/professors         | Create professor           |
| PUT    | /api/professors/{id}    | Update professor           |
| DELETE | /api/professors/{id}    | Delete professor           |

### Departments — `/api/departments`
| Method | Path                      | Description              |
|--------|---------------------------|--------------------------|
| GET    | /api/departments          | List all departments     |
| GET    | /api/departments/{id}     | Get department by ID     |
| POST   | /api/departments          | Create department        |
| PUT    | /api/departments/{id}     | Update department        |
| DELETE | /api/departments/{id}     | Delete department        |

### Courses — `/api/courses`
| Method | Path                                        | Description                     |
|--------|---------------------------------------------|---------------------------------|
| GET    | /api/courses                                | List all courses                |
| GET    | /api/courses/{id}                           | Get course by ID                |
| POST   | /api/courses                                | Create course                   |
| PUT    | /api/courses/{id}                           | Update course                   |
| DELETE | /api/courses/{id}                           | Delete course                   |
| GET    | /api/courses/department/{departmentId}      | Get courses by department       |
| GET    | /api/courses/professor/{professorId}        | Get courses by professor        |

### Course Sections — `/api/course-sections`
| Method | Path                                      | Description                         |
|--------|-------------------------------------------|-------------------------------------|
| GET    | /api/course-sections                      | List all sections                   |
| GET    | /api/course-sections/{id}                 | Get section by ID                   |
| POST   | /api/course-sections                      | Create section                      |
| PUT    | /api/course-sections/{id}                 | Update section                      |
| DELETE | /api/course-sections/{id}                 | Delete section                      |
| GET    | /api/course-sections/course/{courseId}    | Get sections by course              |

### Enrollments — `/api/enrollments`
| Method | Path                                          | Description                      |
|--------|-----------------------------------------------|----------------------------------|
| GET    | /api/enrollments                              | List all enrollments             |
| GET    | /api/enrollments/{id}                         | Get enrollment by ID             |
| POST   | /api/enrollments                              | Enroll student                   |
| PUT    | /api/enrollments/{id}                         | Update enrollment                |
| DELETE | /api/enrollments/{id}                         | Delete enrollment                |
| GET    | /api/enrollments/student/{studentId}          | Get enrollments by student       |
| GET    | /api/enrollments/section/{sectionId}          | Get enrollments by section       |

### Assignments — `/api/assignments`
| Method | Path                                          | Description                     |
|--------|-----------------------------------------------|---------------------------------|
| GET    | /api/assignments                              | List all assignments            |
| GET    | /api/assignments/{id}                         | Get assignment by ID            |
| POST   | /api/assignments                              | Create assignment               |
| PUT    | /api/assignments/{id}                         | Update assignment               |
| DELETE | /api/assignments/{id}                         | Delete assignment               |
| GET    | /api/assignments/section/{sectionId}          | Get assignments by section      |

### Submissions — `/api/submissions`
| Method | Path                                          | Description                      |
|--------|-----------------------------------------------|----------------------------------|
| GET    | /api/submissions                              | List all submissions             |
| GET    | /api/submissions/{id}                         | Get submission by ID             |
| POST   | /api/submissions                              | Create submission                |
| PUT    | /api/submissions/{id}                         | Update / grade submission        |
| DELETE | /api/submissions/{id}                         | Delete submission                |
| GET    | /api/submissions/student/{studentId}          | Get submissions by student       |
| GET    | /api/submissions/assignment/{assignmentId}    | Get submissions for assignment   |

### Exam Results — `/api/exam-results`
| Method | Path                                          | Description                      |
|--------|-----------------------------------------------|----------------------------------|
| GET    | /api/exam-results                             | List all exam results            |
| GET    | /api/exam-results/{id}                        | Get exam result by ID            |
| POST   | /api/exam-results                             | Record exam result               |
| PUT    | /api/exam-results/{id}                        | Update exam result               |
| DELETE | /api/exam-results/{id}                        | Delete exam result               |
| GET    | /api/exam-results/enrollment/{enrollmentId}   | Get results by enrollment        |

### Timetables — `/api/timetables`
| Method | Path                                        | Description                       |
|--------|---------------------------------------------|-----------------------------------|
| GET    | /api/timetables                             | List all timetable entries        |
| GET    | /api/timetables/{id}                        | Get timetable by ID               |
| POST   | /api/timetables                             | Create timetable entry            |
| PUT    | /api/timetables/{id}                        | Update timetable entry            |
| DELETE | /api/timetables/{id}                        | Delete timetable entry            |
| GET    | /api/timetables/day/{dayOfWeek}             | Get entries by day of week        |
| GET    | /api/timetables/section/{sectionId}         | Get entries by section            |

---

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Run the Application

```bash
git clone <repo-url>
cd university-registration
mvn spring-boot:run
```

The application starts on `http://localhost:8080`. Sample data is loaded automatically on startup.

### Build JAR

```bash
mvn clean package
java -jar target/registration-1.0.0.jar
```

---

## H2 Console

The H2 web console is available for browsing the in-memory database during development.

| Setting   | Value                       |
|-----------|-----------------------------|
| URL       | http://localhost:8080/h2-console |
| JDBC URL  | `jdbc:h2:mem:universitydb`  |
| Username  | `sa`                        |
| Password  | *(leave blank)*             |

---

## Sample Data

On startup, `DataLoader` seeds the database with:

- 2 Professors (Dr. Alice Fernandez, Dr. Robert Chen)
- 2 Departments (Computer Science, Mathematics)
- 3 Courses (CS101, CS301, MATH201)
- 2 Course Sections (Spring 2025–2026)
- 3 Students (Emma Watson, James Patel, Sophia Nguyen)
- 3 Enrollments
- 2 Assignments
- 2 Submissions with scores and feedback
- 2 Exam Results (Midterm)
- 4 Timetable entries (Mon/Wed and Tue/Thu slots)

You can query these immediately after startup via the API or browse them in the H2 Console.

---

## Example Request

**Create a Student:**
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "studentNumber": "STU-2025-099",
    "fullName": "Aiden Clarke",
    "email": "aiden.clarke@student.university.edu",
    "enrollmentYear": 2025,
    "gpa": 3.75
  }'
```

**Get All Enrollments for a Student:**
```bash
curl http://localhost:8080/api/enrollments/student/1
```

**Record an Exam Result:**
```bash
curl -X POST http://localhost:8080/api/exam-results \
  -H "Content-Type: application/json" \
  -d '{
    "examDate": "2026-05-15",
    "score": 87.5,
    "examType": "Final",
    "remarks": "Strong performance across all topics.",
    "enrollment": { "id": 1 }
  }'
```
