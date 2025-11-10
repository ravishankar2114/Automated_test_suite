package com.infosys.automated_test_suite.executor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestExecutor {

    @Autowired
    private LoginTestExecutor loginTestExecutor;

    public String executeTest(String message) {

        if (message.contains("LoginTest")) {
            return loginTestExecutor.runTest();
        }

        return "❌ Unknown Test Name";
    }
}
