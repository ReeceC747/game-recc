package com.gamerecc.backend.desktop.view;

import com.gamerecc.backend.desktop.Controller.RecommendationController;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MainView 
{
    private VBox root = new VBox(20);

    public MainView(RecommendationController controller)
    {
        Label title = new Label("GameRecc");
        Label recommendedGameLabel = new Label("No game recommended yet");
        Button recommendationButton = new Button("Get Recommendation");

        recommendationButton.setOnAction(event -> controller.getRecommendation(recommendedGameLabel));

        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
            title,
            recommendedGameLabel,
            recommendationButton
        );

    }

    public VBox getRoot()
    {
        return root;
    }
}
