package com.university.registration.repository;

import com.university.registration.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    Optional<Professor> findByStaffNumber(String staffNumber);

    Optional<Professor> findByEmail(String email);

    List<Professor> findByResearchAreaContainingIgnoreCase(String researchArea);

    List<Professor> findByFullNameContainingIgnoreCase(String name);
}
