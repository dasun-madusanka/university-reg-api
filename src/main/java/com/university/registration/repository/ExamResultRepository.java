package com.university.registration.repository;

import com.university.registration.entity.ExamResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {

    List<ExamResult> findByEnrollmentId(Long enrollmentId);

    List<ExamResult> findByExamType(String examType);

    List<ExamResult> findByExamDateBetween(LocalDate start, LocalDate end);

    List<ExamResult> findByScoreGreaterThanEqual(Double minScore);
}
