package com.gamerecc.backend.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.sun.jna.platform.win32.Crypt32Util;


@Service 
public class SteamCredentialService 
{
    private volatile String apiKey;

    /**
     * encrypts the given API key and stores it in APPDATA
     * @param apiKey
     * @throws IOException
     */
    public void saveKey(String apiKey) throws IOException
    {
        apiKey = apiKey.strip();

        byte[] keyBytes = apiKey.getBytes(StandardCharsets.UTF_8);

        byte[] encryptedKey = Crypt32Util.cryptProtectData(keyBytes);

        String appData = System.getenv("APPDATA");

        Path gameReccDirectory = Path.of(appData, "GameRecc");

        Files.createDirectories(gameReccDirectory);

        Path credentialFile = gameReccDirectory.resolve("steam-credentials.dat");

        Files.write(credentialFile, encryptedKey);

        this.apiKey = apiKey;
    }

    /**
     * Checks if the API key exists in storage and returns it
     * @return returns the stored API key if it exists, returns empty if no such key exists
     * @throws IOException
     */
    public Optional<String> loadKey() throws IOException
    {
        String appData = System.getenv("APPDATA");

        Path apiKeyDat = Path.of(appData, "GameRecc", "steam-credentials.dat");

        if(Files.exists(apiKeyDat))
        {
            byte[] encryptedKeyBites = Files.readAllBytes(apiKeyDat);

            byte[] apiKeyBytes = Crypt32Util.cryptUnprotectData(encryptedKeyBites);

            String apiKey = new String(apiKeyBytes, StandardCharsets.UTF_8);

            this.apiKey = apiKey;

            System.out.println(apiKey);

            return Optional.of(apiKey);
        }
        else
        {
            return Optional.empty();
        }
    }

    public String getApiKey()
    {
        if(apiKey == null)
        {
            throw new IllegalStateException("no API key in storage");
        }

        return apiKey;
    }

}
