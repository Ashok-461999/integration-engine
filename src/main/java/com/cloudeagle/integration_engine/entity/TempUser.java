package com.cloudeagle.integration_engine.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class TempUser {

    @Id
    @GeneratedValue
    private Long id;

    private String sourceSystem;

    @Lob
    private String userJson; // mapped user JSON (fields defined by DB)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSourceSystem() { return sourceSystem; }
    public void setSourceSystem(String sourceSystem) { this.sourceSystem = sourceSystem; }

    public String getUserJson() { return userJson; }
    public void setUserJson(String userJson) { this.userJson = userJson; }
}
