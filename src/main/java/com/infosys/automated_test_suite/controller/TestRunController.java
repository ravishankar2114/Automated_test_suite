package com.infosys.automated_test_suite.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.infosys.automated_test_suite.publisher.TestRunPublisher;
import com.infosys.automated_test_suite.entity.TestRun;
import com.infosys.automated_test_suite.repository.TestRunRepository;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")   // << add this
@RestController
@RequestMapping("/api/runs")
public class TestRunController {

    @Autowired
    private TestRunPublisher publisher;

    @Autowired
    private TestRunRepository testRunRepository;

    @PostMapping("/start")
    public String startTestRun(@RequestParam String testName) {
        String message = "Start Test: " + testName;
        publisher.sendTestRunRequest(message);
        System.out.println("🧪 Test Run Triggered: " + testName);
        return "✅ Test Run '" + testName + "' scheduled successfully!";
    }

    @GetMapping("/all")
    public List<TestRun> getAllRuns() {
        return testRunRepository.findAll();
    }
}
