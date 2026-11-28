package com.digitalcapital.campaign;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CampaignIntegrationTest {

    @LocalServerPort
    private int port;

    @Test
    void applicationStartsSuccessfully() {
        assertTrue(port > 0);
    }

    @Test
    void campaignEndpointRejectsRequestWithoutToken() throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + "/api/campaigns"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        assertTrue(
                response.statusCode() == 401 ||
                response.statusCode() == 403
        );
    }
}