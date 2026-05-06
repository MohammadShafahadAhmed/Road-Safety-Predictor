package com.shafahad.roadsafetypredictor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shafahad.roadsafetypredictor.model.RiskData;

public interface RiskRepository extends JpaRepository<RiskData, Long> {
	
	
}