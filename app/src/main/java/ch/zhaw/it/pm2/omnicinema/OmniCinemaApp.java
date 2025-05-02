package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OmniCinemaApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(OmniCinemaApp.class.getResource("LandingPageGUI.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 750);
        stage.setTitle("OmniCinema");
        stage.setScene(scene);
        stage.show();
        List<CinemaHall> cinemaHallList = new ArrayList<>();
        Cinema cinema = new Cinema("Cinema1", cinemaHallList,Location.BERN);

        LandingPageGUI landingPageGUI = fxmlLoader.getController();
        landingPageGUI.initialize(cinema);

        landingPageGUI.addFilm(new Film("Action Film", Language.DE, List.of(Genre.ACTION), AgeRestriction.SIX, "Ein spannender Actionfilm", 100));
        landingPageGUI.addFilm(new Film("Comedy Film", Language.EN, List.of(Genre.COMEDY), AgeRestriction.NONE, "Ein spannender Comedyfilm", 120));
        landingPageGUI.addFilm(new Film("Drama Film", Language.FR, List.of(Genre.DRAMA), AgeRestriction.EIGHTEEN, "Ein spannender Dramafilm", 140));
        landingPageGUI.addFilm(new Film("Drama & Action Film", Language.DE, List.of(Genre.ACTION, Genre.DRAMA), AgeRestriction.TWELVE, "Ein spannender Actionfilm", 120));
        landingPageGUI.addFilm(new Film("Horror Film", Language.DE, List.of(Genre.HORROR), AgeRestriction.EIGHTEEN, "Ein spannender Actionfilm", 120));



    }

    public static void main(String[] args) {
        launch();
    }
}
