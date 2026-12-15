package com.Trungduc.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloWithNameReturnsGreeting() throws Exception {
        mockMvc.perform(get("/api/hello").param("name", "Trung"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Xin chào, Trung!"));
    }

    @Test
    void helloWithoutNameReturnsDefaultGreeting() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Xin chào, World!"));
    }

    @Test
    void helloWithBlankNameReturnsDefaultGreeting() throws Exception {
        mockMvc.perform(get("/api/hello").param("name", "   "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Xin chào, World!"));
    }
}
