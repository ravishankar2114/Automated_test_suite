package com.infosys.automated_test_suite;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String sayHello() {
        return "✅ Hello! Your Spring Boot project is running perfectly.";
    }
}
