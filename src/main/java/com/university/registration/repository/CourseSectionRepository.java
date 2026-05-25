package com.university.registration.repository;

import com.university.registration.entity.CourseSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseSectionRepository extends JpaRepository<CourseSection, Long> {

    List<CourseSection> findByCourseId(Long courseId);

    List<CourseSection> findBySemesterAndAcademicYear(String semester, String academicYear);

    List<CourseSection> findByRoom(String room);

    List<CourseSection> findByAcademicYear(String academicYear);
}
