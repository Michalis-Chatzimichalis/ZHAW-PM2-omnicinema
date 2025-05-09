package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.Cinema;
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
        DataLoader dataLoader = new DataLoader();
        try {
            cinemas = dataLoader.loadCinemasWithScreenings();
        } catch (Exception e) {
            throw new RuntimeException("Failed to load sample data", e);
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/LandingPageGUI.fxml"));
        Scene landingPageScene = new Scene(loader.load(), 1100, 750);
        LandingPageGUI landingPageGUI = loader.getController();
        NavigationManager nav = new NavigationManager(stage, cinemas, landingPageScene);
        LandingPageController controller = new LandingPageController(cinemas, landingPageGUI, nav);
        landingPageGUI.setLandingPageController(controller);
        stage.setScene(landingPageScene);
        stage.setTitle("OmniCinema");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}