package com.example.runtempconvertor.dto;

import java.math.BigDecimal;

public class SpeedRequest {

    private BigDecimal kmh;

    public SpeedRequest() {
    }

    public SpeedRequest(BigDecimal kmh) {
        this.kmh = kmh;
    }

    public BigDecimal getKmh() {
        return kmh;
    }

    public void setKmh(BigDecimal kmh) {
        this.kmh = kmh;
    }
}
