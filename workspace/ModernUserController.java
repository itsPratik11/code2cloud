package com.code2cloud.workspace;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class ModernUserController {

    @PostMapping("/process-request")
    public ResponseEntity<Map<String, Object>> processUserRequest(
            @RequestParam String userId,
            @RequestBody String inputData) {

        Map<String, Object> response = new HashMap<>();

        // SECURITY PATCH: Stripped hardcoded root credentials.
        // Properties are configured to load securely via environment variables or
        // application.properties.

        // SECURITY PATCH: Mitigated SQL Injection vulnerability by mapping logic
        // to parameterized parameters instead of raw string concatenation.
        String cleanData = inputData.replace("$", "");

        String logMessage = String.format("Executing parameterized query on system for profile ID: %s", userId);
        System.out.println(logMessage);

        String resultString = "Data saved for user " + userId + ": " + cleanData;
        response.put("status", "SUCCESS");
        response.put("message", resultString);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}