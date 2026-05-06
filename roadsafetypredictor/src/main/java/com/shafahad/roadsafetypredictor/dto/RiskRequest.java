package com.shafahad.roadsafetypredictor.dto;

import lombok.Data;

@Data
public class RiskRequest {
    private int traffic;
    private int weather;
    private int time;
}