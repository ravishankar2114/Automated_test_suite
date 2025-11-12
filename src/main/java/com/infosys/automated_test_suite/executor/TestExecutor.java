package com.infosys.automated_test_suite.executor;

import com.infosys.automated_test_suite.executor.tests.LoginTestExecutor;
import com.infosys.automated_test_suite.executor.tests.InvalidLoginTestExecutor;
import com.infosys.automated_test_suite.executor.tests.LogoutTestExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestExecutor {

    @Autowired
    private LoginTestExecutor loginTestExecutor;

    @Autowired
    private InvalidLoginTestExecutor invalidLoginTestExecutor;

    @Autowired
    private LogoutTestExecutor logoutTestExecutor;

    public String executeTest(String message) {

        System.out.println("🔍 Incoming message: " + message);

        if (message.contains("LoginTest")) {
            return loginTestExecutor.runTest();
        } else if (message.contains("InvalidLoginTest")) {
            return invalidLoginTestExecutor.runTest();
        } else if (message.contains("LogoutTest")) {
            return logoutTestExecutor.runTest();
        }

        return "❌ Unknown Test Name";
    }
}
