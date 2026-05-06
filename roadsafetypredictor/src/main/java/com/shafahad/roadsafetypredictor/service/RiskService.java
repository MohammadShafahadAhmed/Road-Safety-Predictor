package com.shafahad.roadsafetypredictor.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shafahad.roadsafetypredictor.dto.RiskRequest;
import com.shafahad.roadsafetypredictor.model.RiskData;
import com.shafahad.roadsafetypredictor.repository.RiskRepository;

@Service
public class RiskService {

    @Autowired
    private RiskRepository repository;

    public RiskData calculateRisk(RiskRequest request) {

        double score = (request.getTraffic() * 0.4)
                     + (request.getWeather() * 0.3)
                     + (request.getTime() * 0.3);

        String level;

        if (score < 4) {
            level = "LOW";
        } else if (score < 7) {
            level = "MEDIUM";
        } else {
            level = "HIGH";
        }

        RiskData data = new RiskData();
        data.setTraffic(request.getTraffic());
        data.setWeather(request.getWeather());
        data.setTime(request.getTime());
        data.setRiskScore(score);
        data.setRiskLevel(level);

        return repository.save(data);
    }
}