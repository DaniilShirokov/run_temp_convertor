package com.example.runtempconvertor.service;

import com.example.runtempconvertor.dto.SpeedResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Service;

@Service
public class SpeedConverterService {

    public SpeedResponse convert(BigDecimal kmh) {
        validateSpeed(kmh);

        BigDecimal minutesPerKm = BigDecimal.valueOf(60)
                .divide(kmh, 2, RoundingMode.HALF_UP);

        return new SpeedResponse(kmh, minutesPerKm);
    }

    private void validateSpeed(BigDecimal kmh) {
        if (kmh == null) {
            throw new IllegalArgumentException("Speed value kmh is required.");
        }

        if (kmh.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Speed value kmh must be greater than 0.");
        }
    }
}
