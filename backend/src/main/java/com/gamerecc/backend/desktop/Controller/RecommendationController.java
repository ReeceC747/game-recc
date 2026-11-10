package com.gamerecc.backend.desktop.controller;

import javafx.scene.control.Label;
import com.gamerecc.backend.service.GameCatalogService;
import javafx.concurrent.Task;
import com.gamerecc.backend.model.SteamApp;
import com.gamerecc.backend.service.GameCatalogService;

public class RecommendationController 
{
    private final GameCatalogService gameCatalogService;

    public RecommendationController(GameCatalogService gameCatalogService)
    {
        this.gameCatalogService = gameCatalogService;
    }

    public void getRecommendation(Label recommendedGameLabel)
    {
        Task<SteamApp> recommendationTask = new Task<>() 
        {
            @Override 
            protected SteamApp call()
            {
                return gameCatalogService.getRandomGame();
            }
        };

        recommendationTask.setOnSucceeded(event -> {
            SteamApp game = recommendationTask.getValue();
            recommendedGameLabel.setText(game.getName());
        });

        recommendationTask.setOnFailed(event -> {
            recommendedGameLabel.setText("Failed to get recommendation");
            recommendationTask.getException().printStackTrace();
        });

        Thread thread = new Thread(recommendationTask);
        thread.setDaemon(true);
        thread.start();
    }
}
