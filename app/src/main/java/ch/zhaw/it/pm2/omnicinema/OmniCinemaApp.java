package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class OmniCinemaApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        List<Cinema> cinemas;
        try {
            cinemas = DataLoader.loadCinemasWithScreenings();
        } catch (Exception e) {
            throw new RuntimeException("Failed to load sample data", e);
        }
        System.out.println("Loaded " + cinemas.size() + " cinemas");

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/LandingPageGUI.fxml"));
        Scene landingPageScene = new Scene(loader.load(), 1100, 750);
        LandingPageGUI landingPageGUI = loader.getController();
        new LandingPageController(cinemas, landingPageGUI);
        NavigationManager nav = new NavigationManager(stage, cinemas, landingPageScene, landingPageGUI);
        landingPageGUI.setNavigationManager(nav);
        stage.setScene(landingPageScene);
        stage.setTitle("OmniCinema");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}