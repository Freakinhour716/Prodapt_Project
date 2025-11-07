// src/main/java/com/example/demo/service/ChatbotService.java
package com.example.demo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ChatbotService {

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    private final DeviceService deviceService;
    private final LicenseService licenseService;
    private final AssignmentService assignmentService;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public ChatbotService(DeviceService deviceService, LicenseService licenseService, AssignmentService assignmentService) {
        this.deviceService = deviceService;
        this.licenseService = licenseService;
        this.assignmentService = assignmentService;
    }

    public String generateResponse(String userQuery) {
        try {
            // 1️⃣ Fetch system context
            List<?> devices = deviceService.getAllDevices();
            List<?> licenses = licenseService.getAllLicenses();
            List<?> assignments = assignmentService.getAllAssignments();

            // 2️⃣ Build summarized context
            String contextSummary = String.format("""
                Devices: %d total.
                Licenses: %d total.
                Assignments: %d total.
                Example Device IDs: %s.
                Example License Keys: %s.
            """,
                devices.size(),
                licenses.size(),
                assignments.size(),
                devices.stream().limit(3).map(Object::toString).toList(),
                licenses.stream().limit(3).map(Object::toString).toList()
            );

            // 3️⃣ Build prompt
            String prompt = """
                You are a smart assistant for a License Tracker system.
                Here is the current system context:
                %s
                User query: %s
                Please provide a concise, accurate response.
                If you don't have enough data, say "I don’t know".
            """.formatted(contextSummary, userQuery);

            // 4️⃣ Prepare JSON body for Gemini API
            String requestBody = """
                {
                  "contents": [
                    {
                      "parts": [
                        { "text": "%s" }
                      ]
                    }
                  ]
                }
            """.formatted(prompt.replace("\"", "\\\""));

            // 5️⃣ Call Gemini API
//            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
//            headers.set("Authorization", "Bearer " + geminiApiKey);
//            headers.set("Content-Type", "application/json");
//
//            org.springframework.http.HttpEntity<String> entity =
//                    new org.springframework.http.HttpEntity<>(requestBody, headers);

           // String result = restTemplate.postForObject(geminiApiUrl, entity, String.class);
         // ✅ Append the key to the URL instead of Authorization header
            String url = geminiApiUrl + "?key=" + geminiApiKey;

            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.set("Content-Type", "application/json");

            org.springframework.http.HttpEntity<String> entity =
                    new org.springframework.http.HttpEntity<>(requestBody, headers);

            String result = restTemplate.postForObject(url, entity, String.class);

            // 6️⃣ Parse Gemini’s response
            JsonNode json = mapper.readTree(result);
            String answer = json.path("candidates").path(0).path("content").path("parts").path(0).path("text").asText();

            return (answer == null || answer.isEmpty())
                    ? "Sorry, I couldn’t generate a meaningful response."
                    : answer;

        } catch (Exception e) {
            e.printStackTrace();
            return "⚠️ Internal error while contacting Gemini API.";
        }
    }
}
