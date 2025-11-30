package com.cloudeagle.integration_engine.repository;

import com.cloudeagle.integration_engine.entity.FieldMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FieldMappingRepository
        extends JpaRepository<FieldMapping, Long> {

    List<FieldMapping> findByAppName(String appName);
}
