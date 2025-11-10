package com.infosys.automated_test_suite.publisher;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.infosys.automated_test_suite.config.RabbitMQConfig.TEST_RUN_QUEUE;

@Service
public class TestRunPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendTestRunRequest(String message) {
        rabbitTemplate.convertAndSend(TEST_RUN_QUEUE, message);
        System.out.println("📤 Sent message to RabbitMQ: " + message);
    }
}
