package com.example.runtempconvertor.dto;

import java.math.BigDecimal;

public class SpeedResponse {

    private BigDecimal kmh;
    private BigDecimal minutesPerKm;

    public SpeedResponse() {
    }

    public SpeedResponse(BigDecimal kmh, BigDecimal minutesPerKm) {
        this.kmh = kmh;
        this.minutesPerKm = minutesPerKm;
    }

    public BigDecimal getKmh() {
        return kmh;
    }

    public void setKmh(BigDecimal kmh) {
        this.kmh = kmh;
    }

    public BigDecimal getMinutesPerKm() {
        return minutesPerKm;
    }

    public void setMinutesPerKm(BigDecimal minutesPerKm) {
        this.minutesPerKm = minutesPerKm;
    }
}
