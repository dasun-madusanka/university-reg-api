package com.university.registration.service;

import com.university.registration.entity.*;
import com.university.registration.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;
    private final CourseSectionRepository courseSectionRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;
    private final ExamResultRepository examResultRepository;
    private final TimetableRepository timetableRepository;

    public DataLoader(
            StudentRepository studentRepository,
            ProfessorRepository professorRepository,
            DepartmentRepository departmentRepository,
            CourseRepository courseRepository,
            CourseSectionRepository courseSectionRepository,
            EnrollmentRepository enrollmentRepository,
            AssignmentRepository assignmentRepository,
            SubmissionRepository submissionRepository,
            ExamResultRepository examResultRepository,
            TimetableRepository timetableRepository) {
        this.studentRepository = studentRepository;
        this.professorRepository = professorRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
        this.courseSectionRepository = courseSectionRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.assignmentRepository = assignmentRepository;
        this.submissionRepository = submissionRepository;
        this.examResultRepository = examResultRepository;
        this.timetableRepository = timetableRepository;
    }

    @Override
    public void run(String... args) {

        // === PROFESSORS ===
        Professor prof1 = new Professor();
        prof1.setStaffNumber("STAFF-001");
        prof1.setFullName("Dr. Alice Fernandez");
        prof1.setEmail("a.fernandez@university.edu");
        prof1.setOfficeLocation("Block A, Room 201");
        prof1.setResearchArea("Machine Learning");
        professorRepository.save(prof1);

        Professor prof2 = new Professor();
        prof2.setStaffNumber("STAFF-002");
        prof2.setFullName("Dr. Robert Chen");
        prof2.setEmail("r.chen@university.edu");
        prof2.setOfficeLocation("Block B, Room 105");
        prof2.setResearchArea("Software Engineering");
        professorRepository.save(prof2);

        // === DEPARTMENTS ===
        Department dept1 = new Department();
        dept1.setName("Computer Science");
        dept1.setCode("CS");
        dept1.setFaculty("Engineering");
        departmentRepository.save(dept1);

        Department dept2 = new Department();
        dept2.setName("Mathematics");
        dept2.setCode("MATH");
        dept2.setFaculty("Science");
        departmentRepository.save(dept2);

        // === COURSES ===
        Course course1 = new Course();
        course1.setCourseCode("CS101");
        course1.setTitle("Introduction to Programming");
        course1.setCredits(3);
        course1.setDescription("Fundamentals of programming using Python.");
        course1.setMaxEnrollment(40);
        course1.setDepartment(dept1);
        course1.setProfessor(prof1);
        courseRepository.save(course1);

        Course course2 = new Course();
        course2.setCourseCode("CS301");
        course2.setTitle("Data Structures & Algorithms");
        course2.setCredits(4);
        course2.setDescription("Core data structures and algorithm design techniques.");
        course2.setMaxEnrollment(35);
        course2.setDepartment(dept1);
        course2.setProfessor(prof2);
        courseRepository.save(course2);

        Course course3 = new Course();
        course3.setCourseCode("MATH201");
        course3.setTitle("Calculus II");
        course3.setCredits(3);
        course3.setDescription("Integral calculus and series.");
        course3.setMaxEnrollment(50);
        course3.setDepartment(dept2);
        course3.setProfessor(prof2);
        courseRepository.save(course3);

        // === COURSE SECTIONS ===
        CourseSection section1 = new CourseSection();
        section1.setSemester("Spring");
        section1.setAcademicYear("2025-2026");
        section1.setRoom("Room 101");
        section1.setSchedule("Mon/Wed 09:00-10:30");
        section1.setCourse(course1);
        courseSectionRepository.save(section1);

        CourseSection section2 = new CourseSection();
        section2.setSemester("Spring");
        section2.setAcademicYear("2025-2026");
        section2.setRoom("Room 205");
        section2.setSchedule("Tue/Thu 11:00-12:30");
        section2.setCourse(course2);
        courseSectionRepository.save(section2);

        // === STUDENTS ===
        Student student1 = new Student();
        student1.setStudentNumber("STU-2023-001");
        student1.setFullName("Emma Watson");
        student1.setEmail("emma.watson@student.university.edu");
        student1.setEnrollmentYear(2023);
        student1.setGpa(3.85);
        studentRepository.save(student1);

        Student student2 = new Student();
        student2.setStudentNumber("STU-2022-042");
        student2.setFullName("James Patel");
        student2.setEmail("james.patel@student.university.edu");
        student2.setEnrollmentYear(2022);
        student2.setGpa(3.50);
        studentRepository.save(student2);

        Student student3 = new Student();
        student3.setStudentNumber("STU-2024-015");
        student3.setFullName("Sophia Nguyen");
        student3.setEmail("sophia.nguyen@student.university.edu");
        student3.setEnrollmentYear(2024);
        student3.setGpa(3.92);
        studentRepository.save(student3);

        // === ENROLLMENTS ===
        Enrollment enrollment1 = new Enrollment();
        enrollment1.setEnrollmentDate(LocalDate.of(2026, 1, 15));
        enrollment1.setStatus("ACTIVE");
        enrollment1.setGrade(null);
        enrollment1.setStudent(student1);
        enrollment1.setCourseSection(section1);
        enrollmentRepository.save(enrollment1);

        Enrollment enrollment2 = new Enrollment();
        enrollment2.setEnrollmentDate(LocalDate.of(2026, 1, 15));
        enrollment2.setStatus("ACTIVE");
        enrollment2.setGrade(null);
        enrollment2.setStudent(student2);
        enrollment2.setCourseSection(section2);
        enrollmentRepository.save(enrollment2);

        Enrollment enrollment3 = new Enrollment();
        enrollment3.setEnrollmentDate(LocalDate.of(2026, 1, 16));
        enrollment3.setStatus("ACTIVE");
        enrollment3.setGrade(null);
        enrollment3.setStudent(student3);
        enrollment3.setCourseSection(section1);
        enrollmentRepository.save(enrollment3);

        // === ASSIGNMENTS ===
        Assignment assignment1 = new Assignment();
        assignment1.setTitle("Hello World Exercise");
        assignment1.setDescription("Write your first Python program that prints Hello World and performs basic I/O.");
        assignment1.setDueDate(LocalDateTime.of(2026, 2, 14, 23, 59));
        assignment1.setMaxScore(100.0);
        assignment1.setCourseSection(section1);
        assignmentRepository.save(assignment1);

        Assignment assignment2 = new Assignment();
        assignment2.setTitle("Binary Search Tree Implementation");
        assignment2.setDescription("Implement a fully functional BST with insert, delete, and traversal operations.");
        assignment2.setDueDate(LocalDateTime.of(2026, 3, 1, 23, 59));
        assignment2.setMaxScore(150.0);
        assignment2.setCourseSection(section2);
        assignmentRepository.save(assignment2);

        // === SUBMISSIONS ===
        Submission submission1 = new Submission();
        submission1.setSubmittedAt(LocalDateTime.of(2026, 2, 13, 18, 30));
        submission1.setContent("print('Hello, World!')\nname = input('Enter your name: ')\nprint(f'Hello, {name}!')");
        submission1.setScore(95.0);
        submission1.setFeedback("Excellent work. Well-structured and readable code.");
        submission1.setAssignment(assignment1);
        submission1.setStudent(student1);
        submissionRepository.save(submission1);

        Submission submission2 = new Submission();
        submission2.setSubmittedAt(LocalDateTime.of(2026, 2, 14, 20, 00));
        submission2.setContent("print('Hello World')");
        submission2.setScore(80.0);
        submission2.setFeedback("Basic solution works. Could improve with input handling.");
        submission2.setAssignment(assignment1);
        submission2.setStudent(student3);
        submissionRepository.save(submission2);

        // === EXAM RESULTS ===
        ExamResult examResult1 = new ExamResult();
        examResult1.setExamDate(LocalDate.of(2026, 3, 10));
        examResult1.setScore(88.5);
        examResult1.setExamType("Midterm");
        examResult1.setRemarks("Good understanding of core concepts.");
        examResult1.setEnrollment(enrollment1);
        examResultRepository.save(examResult1);

        ExamResult examResult2 = new ExamResult();
        examResult2.setExamDate(LocalDate.of(2026, 3, 10));
        examResult2.setScore(92.0);
        examResult2.setExamType("Midterm");
        examResult2.setRemarks("Outstanding performance.");
        examResult2.setEnrollment(enrollment2);
        examResultRepository.save(examResult2);

        // === TIMETABLES ===
        Timetable timetable1 = new Timetable();
        timetable1.setDayOfWeek("Monday");
        timetable1.setStartTime(LocalTime.of(9, 0));
        timetable1.setEndTime(LocalTime.of(10, 30));
        timetable1.setRoomNumber("Room 101");
        timetable1.setCourseSection(section1);
        timetableRepository.save(timetable1);

        Timetable timetable2 = new Timetable();
        timetable2.setDayOfWeek("Wednesday");
        timetable2.setStartTime(LocalTime.of(9, 0));
        timetable2.setEndTime(LocalTime.of(10, 30));
        timetable2.setRoomNumber("Room 101");
        timetable2.setCourseSection(section1);
        timetableRepository.save(timetable2);

        Timetable timetable3 = new Timetable();
        timetable3.setDayOfWeek("Tuesday");
        timetable3.setStartTime(LocalTime.of(11, 0));
        timetable3.setEndTime(LocalTime.of(12, 30));
        timetable3.setRoomNumber("Room 205");
        timetable3.setCourseSection(section2);
        timetableRepository.save(timetable3);

        Timetable timetable4 = new Timetable();
        timetable4.setDayOfWeek("Thursday");
        timetable4.setStartTime(LocalTime.of(11, 0));
        timetable4.setEndTime(LocalTime.of(12, 30));
        timetable4.setRoomNumber("Room 205");
        timetable4.setCourseSection(section2);
        timetableRepository.save(timetable4);

        System.out.println("===================================================");
        System.out.println("  University Registration System — Data Loaded");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("  JDBC URL:   jdbc:h2:mem:universitydb");
        System.out.println("  API Base:   http://localhost:8080/api");
        System.out.println("===================================================");
    }
}
