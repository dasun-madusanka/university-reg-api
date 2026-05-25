package com.university.registration.repository;

import com.university.registration.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByCourseSectionId(Long courseSectionId);

    List<Assignment> findByDueDateBefore(LocalDateTime date);

    List<Assignment> findByDueDateAfter(LocalDateTime date);

    List<Assignment> findByTitleContainingIgnoreCase(String title);
}
