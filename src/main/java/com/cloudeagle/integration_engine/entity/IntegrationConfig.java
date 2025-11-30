package com.cloudeagle.integration_engine.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class IntegrationConfig {

    @Id
    @GeneratedValue
    private Long id;

    private String appName;
    private String baseUrl;
    private String usersEndpoint;
    private String httpMethod;
    private String authToken;
    private String usersArrayPath; // where the user array lives in JSON

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAppName() { return appName; }
    public void setAppName(String appName) { this.appName = appName; }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public String getUsersEndpoint() { return usersEndpoint; }
    public void setUsersEndpoint(String usersEndpoint) { this.usersEndpoint = usersEndpoint; }

    public String getHttpMethod() { return httpMethod; }
    public void setHttpMethod(String httpMethod) { this.httpMethod = httpMethod; }

    public String getAuthToken() { return authToken; }
    public void setAuthToken(String authToken) { this.authToken = authToken; }

    public String getUsersArrayPath() { return usersArrayPath; }
    public void setUsersArrayPath(String usersArrayPath) { this.usersArrayPath = usersArrayPath; }
}
