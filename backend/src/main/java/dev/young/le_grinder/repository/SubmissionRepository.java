package dev.young.le_grinder.repository;

import dev.young.le_grinder.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubmissionRepository extends JpaRepository<Submission,Integer> {
}