package com.example.runtempconvertor.controller;

import com.example.runtempconvertor.dto.PingResponse;
import com.example.runtempconvertor.dto.SpeedRequest;
import com.example.runtempconvertor.dto.SpeedResponse;
import com.example.runtempconvertor.service.SpeedConverterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/speeds")
@Tag(name = "Speed API", description = "Methods for converting speed and pace")
public class SpeedController {

    private final SpeedConverterService speedConverterService;

    public SpeedController(SpeedConverterService speedConverterService) {
        this.speedConverterService = speedConverterService;
    }

    @GetMapping("/ping")
    @Operation(summary = "Check service status")
    public PingResponse ping() {
        return new PingResponse("OK", "Service is running.");
    }

    @GetMapping("/convert")
    @Operation(summary = "Convert kmh to minutes per km using query param")
    public SpeedResponse convertByParam(@RequestParam BigDecimal kmh) {
        return speedConverterService.convert(kmh);
    }

    @PostMapping("/convert")
    @Operation(summary = "Convert kmh to minutes per km using request body")
    public SpeedResponse convertByBody(@RequestBody SpeedRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required.");
        }

        return speedConverterService.convert(request.getKmh());
    }
}
