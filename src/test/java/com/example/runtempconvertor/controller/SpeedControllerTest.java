package com.example.runtempconvertor.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SpeedControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnConvertedSpeedForGetRequest() throws Exception {
        mockMvc.perform(get("/api/speeds/convert")
                        .param("kmh", "12"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.kmh").value(12))
                .andExpect(jsonPath("$.minutesPerKm").value(5.00));
    }

    @Test
    void shouldReturnPingResponse() throws Exception {
        mockMvc.perform(get("/api/speeds/ping"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("OK"));
    }

    @Test
    void shouldReturnBadRequestForWrongPostBody() throws Exception {
        mockMvc.perform(post("/api/speeds/convert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").exists());
    }
}
