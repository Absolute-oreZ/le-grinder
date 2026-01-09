package dev.young.le_grinder.repository;

import dev.young.le_grinder.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProblemRepository extends JpaRepository<Problem,Integer> {
}