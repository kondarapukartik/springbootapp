package com.example.bfh;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private String name;
    private String regNo;
    private String email;

    // Base URLs and paths (override in application.yml if needed)
    private String baseUrl = "https://bfhldevapigw.healthrx.co.in/hiring";
    private String generatePath = "generateWebhook/JAVA";
    private String submitPath = "testWebhook/JAVA";

    // If API expects "Bearer <token>", set this to "Bearer ". If it expects raw token, leave empty.
    private String authPrefix = "";

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public String getGeneratePath() { return generatePath; }
    public void setGeneratePath(String generatePath) { this.generatePath = generatePath; }

    public String getSubmitPath() { return submitPath; }
    public void setSubmitPath(String submitPath) { this.submitPath = submitPath; }

    public String getAuthPrefix() { return authPrefix; }
    public void setAuthPrefix(String authPrefix) { this.authPrefix = authPrefix; }

    public String generateUrl() {
        return String.format("%s/%s", baseUrl, generatePath);
    }

    public String submitUrl() {
        return String.format("%s/%s", baseUrl, submitPath);
    }
}
