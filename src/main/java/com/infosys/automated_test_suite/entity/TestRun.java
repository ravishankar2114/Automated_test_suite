package com.infosys.automated_test_suite.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "test_runs")
public class TestRun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "screenshot_path")
    private String screenshotPath;
    

    private String testName;
    private String status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String result;

    // ✅ Default constructor
    public TestRun() {}

    // ✅ 3-argument constructor (used in your service)
    public TestRun(String testName, String status, LocalDateTime startTime) {
        this.testName = testName;
        this.status = status;
        this.startTime = startTime;
    }

    // ✅ 4-argument constructor (used in other places)
    public TestRun(String testName, String status, LocalDateTime startTime, String result) {
        this.testName = testName;
        this.status = status;
        this.startTime = startTime;
        this.result = result;
    }

    // ✅ Getters & Setters
    public Long getId() { return id; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }


     // screenshot getting method...
    public String getScreenshotPath() { return screenshotPath; }
    public void setScreenshotPath(String screenshotPath) { this.screenshotPath = screenshotPath; }

}
