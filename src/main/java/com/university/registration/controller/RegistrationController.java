package com.university.registration.controller;

import com.university.registration.entity.*;
import com.university.registration.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RegistrationController {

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

    public RegistrationController(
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

    // ==================== STUDENT ENDPOINTS ====================

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        return studentRepository.findById(id).map(student -> {
            student.setStudentNumber(updated.getStudentNumber());
            student.setFullName(updated.getFullName());
            student.setEmail(updated.getEmail());
            student.setEnrollmentYear(updated.getEnrollmentYear());
            student.setGpa(updated.getGpa());
            return ResponseEntity.ok(studentRepository.save(student));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) return ResponseEntity.notFound().build();
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/students/search")
    public List<Student> searchStudentsByName(@RequestParam String name) {
        return studentRepository.findByFullNameContainingIgnoreCase(name);
    }

    @GetMapping("/students/enrollment-year/{year}")
    public List<Student> getStudentsByEnrollmentYear(@PathVariable Integer year) {
        return studentRepository.findByEnrollmentYear(year);
    }

    // ==================== PROFESSOR ENDPOINTS ====================

    @GetMapping("/professors")
    public List<Professor> getAllProfessors() {
        return professorRepository.findAll();
    }

    @GetMapping("/professors/{id}")
    public ResponseEntity<Professor> getProfessorById(@PathVariable Long id) {
        return professorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/professors")
    @ResponseStatus(HttpStatus.CREATED)
    public Professor createProfessor(@RequestBody Professor professor) {
        return professorRepository.save(professor);
    }

    @PutMapping("/professors/{id}")
    public ResponseEntity<Professor> updateProfessor(@PathVariable Long id, @RequestBody Professor updated) {
        return professorRepository.findById(id).map(professor -> {
            professor.setStaffNumber(updated.getStaffNumber());
            professor.setFullName(updated.getFullName());
            professor.setEmail(updated.getEmail());
            professor.setOfficeLocation(updated.getOfficeLocation());
            professor.setResearchArea(updated.getResearchArea());
            return ResponseEntity.ok(professorRepository.save(professor));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/professors/{id}")
    public ResponseEntity<Void> deleteProfessor(@PathVariable Long id) {
        if (!professorRepository.existsById(id)) return ResponseEntity.notFound().build();
        professorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== DEPARTMENT ENDPOINTS ====================

    @GetMapping("/departments")
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @GetMapping("/departments/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        return departmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/departments")
    @ResponseStatus(HttpStatus.CREATED)
    public Department createDepartment(@RequestBody Department department) {
        return departmentRepository.save(department);
    }

    @PutMapping("/departments/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id, @RequestBody Department updated) {
        return departmentRepository.findById(id).map(dept -> {
            dept.setName(updated.getName());
            dept.setCode(updated.getCode());
            dept.setFaculty(updated.getFaculty());
            return ResponseEntity.ok(departmentRepository.save(dept));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/departments/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        if (!departmentRepository.existsById(id)) return ResponseEntity.notFound().build();
        departmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== COURSE ENDPOINTS ====================

    @GetMapping("/courses")
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return courseRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/courses")
    @ResponseStatus(HttpStatus.CREATED)
    public Course createCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    @PutMapping("/courses/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course updated) {
        return courseRepository.findById(id).map(course -> {
            course.setCourseCode(updated.getCourseCode());
            course.setTitle(updated.getTitle());
            course.setCredits(updated.getCredits());
            course.setDescription(updated.getDescription());
            course.setMaxEnrollment(updated.getMaxEnrollment());
            course.setDepartment(updated.getDepartment());
            course.setProfessor(updated.getProfessor());
            return ResponseEntity.ok(courseRepository.save(course));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        if (!courseRepository.existsById(id)) return ResponseEntity.notFound().build();
        courseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/courses/department/{departmentId}")
    public List<Course> getCoursesByDepartment(@PathVariable Long departmentId) {
        return courseRepository.findByDepartmentId(departmentId);
    }

    @GetMapping("/courses/professor/{professorId}")
    public List<Course> getCoursesByProfessor(@PathVariable Long professorId) {
        return courseRepository.findByProfessorId(professorId);
    }

    // ==================== COURSE SECTION ENDPOINTS ====================

    @GetMapping("/course-sections")
    public List<CourseSection> getAllCourseSections() {
        return courseSectionRepository.findAll();
    }

    @GetMapping("/course-sections/{id}")
    public ResponseEntity<CourseSection> getCourseSectionById(@PathVariable Long id) {
        return courseSectionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/course-sections")
    @ResponseStatus(HttpStatus.CREATED)
    public CourseSection createCourseSection(@RequestBody CourseSection section) {
        return courseSectionRepository.save(section);
    }

    @PutMapping("/course-sections/{id}")
    public ResponseEntity<CourseSection> updateCourseSection(@PathVariable Long id, @RequestBody CourseSection updated) {
        return courseSectionRepository.findById(id).map(section -> {
            section.setSemester(updated.getSemester());
            section.setAcademicYear(updated.getAcademicYear());
            section.setRoom(updated.getRoom());
            section.setSchedule(updated.getSchedule());
            section.setCourse(updated.getCourse());
            return ResponseEntity.ok(courseSectionRepository.save(section));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/course-sections/{id}")
    public ResponseEntity<Void> deleteCourseSection(@PathVariable Long id) {
        if (!courseSectionRepository.existsById(id)) return ResponseEntity.notFound().build();
        courseSectionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/course-sections/course/{courseId}")
    public List<CourseSection> getSectionsByCourse(@PathVariable Long courseId) {
        return courseSectionRepository.findByCourseId(courseId);
    }

    // ==================== ENROLLMENT ENDPOINTS ====================

    @GetMapping("/enrollments")
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    @GetMapping("/enrollments/{id}")
    public ResponseEntity<Enrollment> getEnrollmentById(@PathVariable Long id) {
        return enrollmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/enrollments")
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment createEnrollment(@RequestBody Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    @PutMapping("/enrollments/{id}")
    public ResponseEntity<Enrollment> updateEnrollment(@PathVariable Long id, @RequestBody Enrollment updated) {
        return enrollmentRepository.findById(id).map(enrollment -> {
            enrollment.setEnrollmentDate(updated.getEnrollmentDate());
            enrollment.setStatus(updated.getStatus());
            enrollment.setGrade(updated.getGrade());
            enrollment.setStudent(updated.getStudent());
            enrollment.setCourseSection(updated.getCourseSection());
            return ResponseEntity.ok(enrollmentRepository.save(enrollment));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/enrollments/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        if (!enrollmentRepository.existsById(id)) return ResponseEntity.notFound().build();
        enrollmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/enrollments/student/{studentId}")
    public List<Enrollment> getEnrollmentsByStudent(@PathVariable Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    @GetMapping("/enrollments/section/{sectionId}")
    public List<Enrollment> getEnrollmentsBySection(@PathVariable Long sectionId) {
        return enrollmentRepository.findByCourseSectionId(sectionId);
    }

    // ==================== ASSIGNMENT ENDPOINTS ====================

    @GetMapping("/assignments")
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    @GetMapping("/assignments/{id}")
    public ResponseEntity<Assignment> getAssignmentById(@PathVariable Long id) {
        return assignmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/assignments")
    @ResponseStatus(HttpStatus.CREATED)
    public Assignment createAssignment(@RequestBody Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    @PutMapping("/assignments/{id}")
    public ResponseEntity<Assignment> updateAssignment(@PathVariable Long id, @RequestBody Assignment updated) {
        return assignmentRepository.findById(id).map(assignment -> {
            assignment.setTitle(updated.getTitle());
            assignment.setDescription(updated.getDescription());
            assignment.setDueDate(updated.getDueDate());
            assignment.setMaxScore(updated.getMaxScore());
            assignment.setCourseSection(updated.getCourseSection());
            return ResponseEntity.ok(assignmentRepository.save(assignment));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/assignments/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        if (!assignmentRepository.existsById(id)) return ResponseEntity.notFound().build();
        assignmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/assignments/section/{sectionId}")
    public List<Assignment> getAssignmentsBySection(@PathVariable Long sectionId) {
        return assignmentRepository.findByCourseSectionId(sectionId);
    }

    // ==================== SUBMISSION ENDPOINTS ====================

    @GetMapping("/submissions")
    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    @GetMapping("/submissions/{id}")
    public ResponseEntity<Submission> getSubmissionById(@PathVariable Long id) {
        return submissionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/submissions")
    @ResponseStatus(HttpStatus.CREATED)
    public Submission createSubmission(@RequestBody Submission submission) {
        return submissionRepository.save(submission);
    }

    @PutMapping("/submissions/{id}")
    public ResponseEntity<Submission> updateSubmission(@PathVariable Long id, @RequestBody Submission updated) {
        return submissionRepository.findById(id).map(submission -> {
            submission.setSubmittedAt(updated.getSubmittedAt());
            submission.setContent(updated.getContent());
            submission.setScore(updated.getScore());
            submission.setFeedback(updated.getFeedback());
            submission.setAssignment(updated.getAssignment());
            submission.setStudent(updated.getStudent());
            return ResponseEntity.ok(submissionRepository.save(submission));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/submissions/{id}")
    public ResponseEntity<Void> deleteSubmission(@PathVariable Long id) {
        if (!submissionRepository.existsById(id)) return ResponseEntity.notFound().build();
        submissionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/submissions/student/{studentId}")
    public List<Submission> getSubmissionsByStudent(@PathVariable Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }

    @GetMapping("/submissions/assignment/{assignmentId}")
    public List<Submission> getSubmissionsByAssignment(@PathVariable Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    // ==================== EXAM RESULT ENDPOINTS ====================

    @GetMapping("/exam-results")
    public List<ExamResult> getAllExamResults() {
        return examResultRepository.findAll();
    }

    @GetMapping("/exam-results/{id}")
    public ResponseEntity<ExamResult> getExamResultById(@PathVariable Long id) {
        return examResultRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/exam-results")
    @ResponseStatus(HttpStatus.CREATED)
    public ExamResult createExamResult(@RequestBody ExamResult examResult) {
        return examResultRepository.save(examResult);
    }

    @PutMapping("/exam-results/{id}")
    public ResponseEntity<ExamResult> updateExamResult(@PathVariable Long id, @RequestBody ExamResult updated) {
        return examResultRepository.findById(id).map(result -> {
            result.setExamDate(updated.getExamDate());
            result.setScore(updated.getScore());
            result.setExamType(updated.getExamType());
            result.setRemarks(updated.getRemarks());
            result.setEnrollment(updated.getEnrollment());
            return ResponseEntity.ok(examResultRepository.save(result));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/exam-results/{id}")
    public ResponseEntity<Void> deleteExamResult(@PathVariable Long id) {
        if (!examResultRepository.existsById(id)) return ResponseEntity.notFound().build();
        examResultRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/exam-results/enrollment/{enrollmentId}")
    public List<ExamResult> getExamResultsByEnrollment(@PathVariable Long enrollmentId) {
        return examResultRepository.findByEnrollmentId(enrollmentId);
    }

    // ==================== TIMETABLE ENDPOINTS ====================

    @GetMapping("/timetables")
    public List<Timetable> getAllTimetables() {
        return timetableRepository.findAll();
    }

    @GetMapping("/timetables/{id}")
    public ResponseEntity<Timetable> getTimetableById(@PathVariable Long id) {
        return timetableRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/timetables")
    @ResponseStatus(HttpStatus.CREATED)
    public Timetable createTimetable(@RequestBody Timetable timetable) {
        return timetableRepository.save(timetable);
    }

    @PutMapping("/timetables/{id}")
    public ResponseEntity<Timetable> updateTimetable(@PathVariable Long id, @RequestBody Timetable updated) {
        return timetableRepository.findById(id).map(timetable -> {
            timetable.setDayOfWeek(updated.getDayOfWeek());
            timetable.setStartTime(updated.getStartTime());
            timetable.setEndTime(updated.getEndTime());
            timetable.setRoomNumber(updated.getRoomNumber());
            timetable.setCourseSection(updated.getCourseSection());
            return ResponseEntity.ok(timetableRepository.save(timetable));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/timetables/{id}")
    public ResponseEntity<Void> deleteTimetable(@PathVariable Long id) {
        if (!timetableRepository.existsById(id)) return ResponseEntity.notFound().build();
        timetableRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/timetables/day/{dayOfWeek}")
    public List<Timetable> getTimetablesByDay(@PathVariable String dayOfWeek) {
        return timetableRepository.findByDayOfWeek(dayOfWeek);
    }

    @GetMapping("/timetables/section/{sectionId}")
    public List<Timetable> getTimetablesBySection(@PathVariable Long sectionId) {
        return timetableRepository.findByCourseSectionId(sectionId);
    }
}
