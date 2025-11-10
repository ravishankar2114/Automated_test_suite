package com.infosys.automated_test_suite.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.infosys.automated_test_suite.entity.TestRun;
import com.infosys.automated_test_suite.repository.TestRunRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TestRunService {

    @Autowired
    private TestRunRepository testRunRepository;

    public TestRun saveTestRun(String testName, String status, String resultWithScreenshot) {

        // resultWithScreenshot format = message|screenshotPath
        String[] parts = resultWithScreenshot.split("\\|");

        String resultMessage = parts[0];
        String screenshotPath = parts.length > 1 ? parts[1] : null;

        TestRun testRun = new TestRun();
        testRun.setTestName(testName);
        testRun.setStatus(status);
        testRun.setStartTime(LocalDateTime.now());
        testRun.setEndTime(LocalDateTime.now());
        testRun.setResult(resultMessage);
        testRun.setScreenshotPath(screenshotPath);

        return testRunRepository.save(testRun);
    }

    public List<TestRun> getAllRuns() {
        return testRunRepository.findAll();
    }
}
