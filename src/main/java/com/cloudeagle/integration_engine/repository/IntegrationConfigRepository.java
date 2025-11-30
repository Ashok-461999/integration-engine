package com.cloudeagle.integration_engine.repository;

import com.cloudeagle.integration_engine.entity.IntegrationConfig;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IntegrationConfigRepository
        extends JpaRepository<IntegrationConfig, Long> {

    IntegrationConfig findByAppName(String appName);
}
