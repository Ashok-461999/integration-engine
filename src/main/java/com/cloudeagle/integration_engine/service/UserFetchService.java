package com.cloudeagle.integration_engine.service;

import com.cloudeagle.integration_engine.entity.*;
import com.cloudeagle.integration_engine.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpHeaders;

import java.util.*;

@Service
public class UserFetchService {

    private final IntegrationConfigRepository configRepo;
    private final FieldMappingRepository mappingRepo;
    private final TempUserRepository tempUserRepo;
    private final GenericApiService apiService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public UserFetchService(IntegrationConfigRepository configRepo,
                            FieldMappingRepository mappingRepo,
                            TempUserRepository tempUserRepo,
                            GenericApiService apiService) {
        this.configRepo = configRepo;
        this.mappingRepo = mappingRepo;
        this.tempUserRepo = tempUserRepo;
        this.apiService = apiService;
    }

    public int fetchAndStoreUsers(String appName) {

        IntegrationConfig config = configRepo.findByAppName(appName);
        if (config == null) {
            throw new RuntimeException("No integration config for app: " + appName);
        }

        List<FieldMapping> mappings = mappingRepo.findByAppName(appName);
        if (mappings.isEmpty()) {
            throw new RuntimeException("No field mappings configured for app: " + appName);
        }

        String url = config.getBaseUrl() + config.getUsersEndpoint();

        Map<String, String> headers = new HashMap<>();
        if (config.getAuthToken() != null && !config.getAuthToken().isBlank()) {
            headers.put(HttpHeaders.AUTHORIZATION, config.getAuthToken());
        }

        // Generic API call + parse
        JsonNode root = apiService.callApi(url, config.getHttpMethod(), headers);

        ArrayNode usersArray = extractUsersArray(root, config.getUsersArrayPath());

        int count = 0;
        for (JsonNode userNode : usersArray) {
            ObjectNode mappedUser = objectMapper.createObjectNode();

            for (FieldMapping mapping : mappings) {
                JsonNode valueNode = getByPath(userNode, mapping.getSourceField());
                if (valueNode != null && !valueNode.isMissingNode() && !valueNode.isNull()) {
                    mappedUser.set(mapping.getTargetField(), valueNode);
                }
            }

            TempUser tempUser = new TempUser();
            tempUser.setSourceSystem(appName);
            tempUser.setUserJson(mappedUser.toString());

            tempUserRepo.save(tempUser);
            count++;
        }

        return count;
    }

    private ArrayNode extractUsersArray(JsonNode root, String path) {
        JsonNode current = root;
        if (path != null && !path.isBlank()) {
            for (String part : path.split("\\.")) {
                current = current.path(part);
            }
        }

        if (current.isArray()) {
            return (ArrayNode) current;
        } else {
            // if it's a single object, wrap it
            ArrayNode arr = objectMapper.createArrayNode();
            arr.add(current);
            return arr;
        }
    }

    private JsonNode getByPath(JsonNode node, String path) {
        JsonNode current = node;
        for (String part : path.split("\\.")) {
            current = current.path(part);
        }
        return current;
    }
}
