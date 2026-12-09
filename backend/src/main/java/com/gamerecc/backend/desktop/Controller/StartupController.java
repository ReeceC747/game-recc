package com.gamerecc.backend.desktop.controller;

import com.gamerecc.backend.service.SteamKeyService;

import java.io.IOException;

import com.gamerecc.backend.service.SteamCredentialService;

import javafx.concurrent.Task;
import javafx.scene.control.Label;

public class StartupController 
{

    private final SteamKeyService steamKeyService;
    private final SteamCredentialService steamCredentialService;

    public StartupController(SteamKeyService steamKeyService, SteamCredentialService steamCredentialService)
    {
        this.steamKeyService = steamKeyService;
        this.steamCredentialService = steamCredentialService;

    }

    /**
     * calls verifyKey() from SteamKeyService and prints out whether the key is valid or not using a task
     * @param apiKey
     */
    public void verifyKey(String apiKey, Label statusLabel, Runnable onSuccess)
    {

        Task<Boolean> verificationTask = new Task<>() 
        {
            @Override 
            protected Boolean call() throws Exception
            {
                boolean isValid = steamKeyService.verifyKey(apiKey);

                if(isValid)
                {
                    steamCredentialService.saveKey(apiKey);
                }

                return isValid;
            }    
        };

        verificationTask.setOnSucceeded(event -> 
        {
            boolean isValid = verificationTask.getValue();

            if (isValid)
            {
                statusLabel.setText("Steam API key is valid and saved");
                onSuccess.run();
            }
            else
            {
                statusLabel.setText("Steam API key is invalid, please try again");
            }
        });

        verificationTask.setOnFailed(event -> {
            statusLabel.setText("could not verify Steam API key, please try again");
        });

        Thread thread = new Thread(verificationTask);
        thread.setDaemon(true);
        thread.start();
    }
}
