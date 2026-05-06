package com.shafahad.roadsafetypredictor.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.shafahad.roadsafetypredictor.dto.RiskRequest;
import com.shafahad.roadsafetypredictor.model.RiskData;
import com.shafahad.roadsafetypredictor.service.RiskService;

@Controller
public class RiskController {

    @Autowired
    private RiskService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("riskRequest", new RiskRequest());
        return "index";
    }

    @PostMapping("/predict")
    public String predict(@ModelAttribute RiskRequest request, Model model) {

        RiskData result = service.calculateRisk(request);

        model.addAttribute("result", result);
        return "result";
    }
}
