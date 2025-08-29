package com.example.bfh.service;

import com.example.bfh.AppProperties;
import com.example.bfh.dto.WebhookRequest;
import com.example.bfh.dto.WebhookResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookClient {

    private static final Logger log = LoggerFactory.getLogger(WebhookClient.class);

    private final RestTemplate restTemplate;
    private final AppProperties props;

    public WebhookClient(RestTemplate restTemplate, AppProperties props) {
        this.restTemplate = restTemplate;
        this.props = props;
    }

    public WebhookResponse generateWebhook() {
        String url = props.generateUrl();
        WebhookRequest payload = new WebhookRequest(props.getName(), props.getRegNo(), props.getEmail());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<WebhookRequest> entity = new HttpEntity<>(payload, headers);
        log.info("Calling generateWebhook at: {}", url);
        ResponseEntity<WebhookResponse> resp = restTemplate.exchange(url, HttpMethod.POST, entity, WebhookResponse.class);
        WebhookResponse body = resp.getBody();
        if (body == null) throw new IllegalStateException("generateWebhook returned empty body");
        log.info("Received webhook URL: {}, token: {}", body.getWebhook(), (body.getAccessToken() != null ? "****" : "null"));
        return body;
    }

    public void submitFinalQuery(String targetUrl, String accessToken, String finalQuery) {
        if (targetUrl == null || targetUrl.isBlank()) {
            targetUrl = props.submitUrl();
        }
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String authValue = (props.getAuthPrefix() == null ? "" : props.getAuthPrefix()) + accessToken;
        headers.set("Authorization", authValue);

        String body = "{\"finalQuery\":\"" + finalQuery.replace("\\", "\\\\").replace("\"", "\\\"") + "\"}";

        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        LoggerFactory.getLogger(WebhookClient.class).info("Submitting final query to: {}", targetUrl);
        ResponseEntity<String> resp = restTemplate.exchange(targetUrl, HttpMethod.POST, entity, String.class);
        log.info("Submission status: {} - {}", resp.getStatusCode(), resp.getBody());
    }
}
