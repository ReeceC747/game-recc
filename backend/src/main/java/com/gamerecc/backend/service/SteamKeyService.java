package com.gamerecc.backend.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import org.springframework.stereotype.Service;

@Service 
public class SteamKeyService 
{

    private final HttpClient httpClient;

    public SteamKeyService()
    {
        this.httpClient = HttpClient.newHttpClient();
    }

    /**
     * Verifies if a given Steam API key is valid by making a small HTTP request
     * @param apiKey
     * @return true if the key is valid, false if it isnt
     * @throws IOException
     * @throws InterruptedException
     */
    public boolean verifyKey(String apiKey) throws IOException, InterruptedException
    {

        apiKey = apiKey.strip();

        if(!apiKey.matches("[a-fA-F0-9]{32}"))
        {
            return false;
        }

        //ID from valves example
        String url = String.format("https://api.steampowered.com/ISteamUser/GetPlayerSummaries/v2/?key=%s&steamids=76561197960287930", apiKey);

        HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(url))
        .timeout(Duration.ofSeconds(10))
        .GET()
        .build();

        //sends the HTTP request to Steam put up a task on StartupController to avoid freezing the UI
        HttpResponse<String> response = httpClient.send(
            request, 
            HttpResponse.BodyHandlers.ofString()
        );

        int statusCode = response.statusCode();

        if (statusCode == 200)
        {
            return true;
        }
        else if (statusCode == 401 || statusCode == 403)
        {
            return false;
        }

        throw new IOException("Steam verification returned HTTP " + statusCode);
    }
}
