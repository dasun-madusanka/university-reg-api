package com.university.registration.repository;

import com.university.registration.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByCourseCode(String courseCode);

    List<Course> findByDepartmentId(Long departmentId);

    List<Course> findByProfessorId(Long professorId);

    List<Course> findByCredits(Integer credits);

    List<Course> findByTitleContainingIgnoreCase(String title);
}
