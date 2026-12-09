package com.gamerecc.backend.desktop.view;

import com.gamerecc.backend.desktop.controller.StartupController;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.PasswordField;

public class StartupView 
{
    private VBox root = new VBox(20);

    public StartupView(StartupController controller, Runnable onSuccess)
    {
        Label welcomeMessage = new Label("Welcome to GameRecc");
        Label missingKeyMessage = new Label("No Steam API Key detected");
        Label statusLabel = new Label("");
        PasswordField keyField = new PasswordField();
        Button submitButton = new Button("Submit");

        keyField.setPromptText("Enter Steam API key");
        keyField.setMaxWidth(300);

        //When the user hits Enter on the API key field prompt
        keyField.setOnAction(event -> controller.verifyKey(keyField.getText(), statusLabel, onSuccess));

        submitButton.setOnAction(event -> 
            controller.verifyKey(keyField.getText(), statusLabel, onSuccess
        
        ));

        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
            welcomeMessage,
            missingKeyMessage,
            keyField,
            submitButton,
            statusLabel
        );
    }

    public VBox getRoot()
    {
        return root;
    }
}
