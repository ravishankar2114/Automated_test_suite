package com.infosys.automated_test_suite.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.infosys.automated_test_suite.entity.TestRun;

@Repository
public interface TestRunRepository extends JpaRepository<TestRun, Long> {
}
