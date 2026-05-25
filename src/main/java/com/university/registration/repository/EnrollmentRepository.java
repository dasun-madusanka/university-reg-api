package com.university.registration.repository;

import com.university.registration.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseSectionId(Long courseSectionId);

    List<Enrollment> findByStatus(String status);

    List<Enrollment> findByStudentIdAndStatus(Long studentId, String status);

    boolean existsByStudentIdAndCourseSectionId(Long studentId, Long courseSectionId);
}
