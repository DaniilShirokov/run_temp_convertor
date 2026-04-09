package com.example.runtempconvertor.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.runtempconvertor.dto.SpeedResponse;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class SpeedConverterServiceTest {

    private final SpeedConverterService speedConverterService = new SpeedConverterService();

    @Test
    void shouldConvertKmhToMinutesPerKm() {
        SpeedResponse response = speedConverterService.convert(new BigDecimal("12"));

        assertEquals(new BigDecimal("12"), response.getKmh());
        assertEquals(new BigDecimal("5.00"), response.getMinutesPerKm());
    }

    @Test
    void shouldThrowExceptionWhenSpeedIsZero() {
        assertThrows(IllegalArgumentException.class,
                () -> speedConverterService.convert(BigDecimal.ZERO));
    }
}
