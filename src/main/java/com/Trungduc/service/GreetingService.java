package com.Trungduc.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
@Service
public class GreetingService {

    public String getGreeting(String name) {
        return "Xin chao " + name;
    }

    @Value("${app.greeting-prefix}")
    private String greetingPrefix;

    public String greeting(String name){
        return greetingPrefix + " " + name;
    }
}
