package com.infosys.automated_test_suite.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.infosys.automated_test_suite.executor.TestExecutor;
import com.infosys.automated_test_suite.service.TestRunService;
import static com.infosys.automated_test_suite.config.RabbitMQConfig.TEST_RUN_QUEUE;

@Service
public class TestRunConsumer {

    @Autowired
    private TestExecutor testExecutor;

    @Autowired
    private TestRunService testRunService;

    @RabbitListener(queues = TEST_RUN_QUEUE)
    public void receiveMessage(String message) {
        System.out.println("\n📩 Received from RabbitMQ: " + message);
        System.out.println("🧪 Executing automated regression test: " + message);

        String result = testExecutor.executeTest(message);
        System.out.println(result);

        // The part of saving results in MySQL...
        testRunService.saveTestRun(message, "COMPLETED", result);
        System.out.println("💾 TestRun saved in database.");
    }
}
