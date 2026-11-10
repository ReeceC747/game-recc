package com.gamerecc.backend.desktop.controller;

import com.gamerecc.backend.service.SteamKeyService;

import javafx.concurrent.Task;
import javafx.scene.control.Label;

public class StartupController 
{

    private final SteamKeyService steamKeyService;

    public StartupController(SteamKeyService steamKeyService)
    {
        this.steamKeyService = steamKeyService;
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
                return steamKeyService.verifyKey(apiKey);
            }    
        };

        verificationTask.setOnSucceeded(event -> 
        {
            boolean isValid = verificationTask.getValue();

            if (isValid)
            {
                statusLabel.setText("Steam API key is valid");
                onSuccess.run();
            }
            else
            {
                statusLabel.setText("Steam API key is invalid, please try again");
            }
        });

        verificationTask.setOnFailed(event -> {
            statusLabel.setText("could not verify Steam API key, please try again");
            verificationTask.getException().printStackTrace();
        });

        Thread thread = new Thread(verificationTask);
        thread.setDaemon(true);
        thread.start();
    }
}
