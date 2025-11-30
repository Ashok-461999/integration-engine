package com.cloudeagle.integration_engine.repository;

import com.cloudeagle.integration_engine.entity.TempUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TempUserRepository
        extends JpaRepository<TempUser, Long> {
}
