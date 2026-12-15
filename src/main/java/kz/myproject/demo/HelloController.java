package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public Map<String, String> sayHello(@RequestParam(defaultValue = "Студент") String name) {
        return Map.of(
            "status", "success",
            "message", "Привет, " + name + "! Бэкенд работает."
        );
    }
}
