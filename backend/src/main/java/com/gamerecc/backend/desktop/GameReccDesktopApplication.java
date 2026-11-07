package com.gamerecc.backend.desktop;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.WebApplicationType;
import com.gamerecc.backend.BackendApplication;
import com.gamerecc.backend.desktop.Controller.RecommendationController;
import com.gamerecc.backend.desktop.view.MainView;
import com.gamerecc.backend.service.GameCatalogService;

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
    public void start(Stage primaryStage)
    {
        GameCatalogService gameCatalogService = springContext.getBean(GameCatalogService.class);

        RecommendationController controller = new RecommendationController(gameCatalogService);

        MainView mainView = new MainView(controller);


        Scene scene = new Scene(mainView.getRoot(), 800, 600);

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