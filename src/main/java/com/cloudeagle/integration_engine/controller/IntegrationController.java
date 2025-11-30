package com.cloudeagle.integration_engine.controller;

import com.cloudeagle.integration_engine.service.UserFetchService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/integrations")
public class IntegrationController {

    private final UserFetchService userFetchService;

    public IntegrationController(UserFetchService userFetchService) {
        this.userFetchService = userFetchService;
    }

    // Example: POST /integrations/calendly/users/fetch
    @PostMapping("/{appName}/users/fetch")
    public String fetchUsers(@PathVariable String appName) {
        int count = userFetchService.fetchAndStoreUsers(appName);
        return "Fetched and stored " + count + " users for app: " + appName;
    }
}
