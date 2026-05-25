package com.university.registration.repository;

import com.university.registration.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentNumber(String studentNumber);

    Optional<Student> findByEmail(String email);

    List<Student> findByEnrollmentYear(Integer enrollmentYear);

    List<Student> findByGpaGreaterThanEqual(Double minGpa);

    List<Student> findByFullNameContainingIgnoreCase(String name);
}
