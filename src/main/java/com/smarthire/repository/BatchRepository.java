package com.smarthire.repository;

import com.smarthire.model.OnboardingBatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchRepository extends JpaRepository<OnboardingBatch, Long> {
}