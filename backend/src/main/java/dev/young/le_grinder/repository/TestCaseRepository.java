package dev.young.le_grinder.repository;

import dev.young.le_grinder.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestCaseRepository extends JpaRepository<TestCase,Integer> {
}