package com.infosys.automated_test_suite.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String TEST_RUN_QUEUE = "test_run_queue";

    @Bean
    public Queue testRunQueue() {
        // durable = true ensures the queue survives RabbitMQ restarts
        return new Queue(TEST_RUN_QUEUE, true);
    }
}
