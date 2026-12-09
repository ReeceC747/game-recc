package com.gamerecc.backend.desktop;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.WebApplicationType;
import com.gamerecc.backend.BackendApplication;
import com.gamerecc.backend.desktop.controller.RecommendationController;
import com.gamerecc.backend.desktop.controller.StartupController;
import com.gamerecc.backend.desktop.view.MainView;
import com.gamerecc.backend.desktop.view.StartupView;
import com.gamerecc.backend.service.GameCatalogService;
import com.gamerecc.backend.service.SteamCredentialService;
import com.gamerecc.backend.service.SteamKeyService;
import com.sun.jna.platform.win32.Win32Exception;

public class GameReccDesktopApplication extends Application
{

    private ConfigurableApplicationContext springContext;

    @Override 
    public void init()
    {
        SpringApplication application = new SpringApplication(BackendApplication.class);

        application.setWebApplicationType(WebApplicationType.NONE); // Disable web environment for desktop application

        springContext = application.run();

    }

    @Override
    public void start(Stage primaryStage) throws IOException
    {
        GameCatalogService gameCatalogService = springContext.getBean(GameCatalogService.class);
        SteamKeyService steamKeyService = springContext.getBean(SteamKeyService.class);
        SteamCredentialService steamCredentialService = springContext.getBean(SteamCredentialService.class);

        RecommendationController recController = new RecommendationController(gameCatalogService);
        StartupController startupController = new StartupController(steamKeyService, steamCredentialService);

        MainView mainView = new MainView(recController);  

        Scene scene = new Scene(new VBox(), 800, 600);

        Runnable showMainView = () -> {
            scene.setRoot(mainView.getRoot());
        };

        StartupView startupView = new StartupView(startupController, showMainView);        

        try
        {
            Optional<String> savedKey = steamCredentialService.loadKey(); 
            
            if(savedKey.isPresent())
            {
                showMainView.run();
            }
            else
            {
                scene.setRoot(startupView.getRoot());
            }

        }
        catch(IOException | Win32Exception e)
        {
            System.err.println("Unable to load saved Steam credentials");
            scene.setRoot(startupView.getRoot());
        }
        
        primaryStage.setTitle("GameRecc");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @Override 
    public void stop()
    {
        if(springContext != null)
        {
            springContext.close();
        }
    }

    public static void main(String[] args)
    {
        // Launch the JavaFX application and invokes start() method
        launch(args);
    }

}