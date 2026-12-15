package com.Trungduc.controller;

import com.Trungduc.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final GreetingService greetingService;

    public HelloController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/hello")
    public String getHello(@RequestParam(defaultValue = "ban") String name) {
        return greetingService.getGreeting(name);
    }

    @GetMapping("/greeting")
    public String getGreeting(@RequestParam String name){
        return greetingService.greeting(name);
    }
}
