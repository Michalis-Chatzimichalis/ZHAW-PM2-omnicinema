package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class OmniCinemaApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Load GUI from FXML
        FXMLLoader fxmlLoader = new FXMLLoader(Thread.currentThread().getContextClassLoader().getResource("LandingPageGUI.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1100, 750);
        LandingPageGUI landingPageGUI = fxmlLoader.getController();

        // Create model (Cinema + Screenings)
        List<Seat> seats = List.of(
                new Seat('A', 1, SeatStatus.FREE),
                new Seat('A', 2, SeatStatus.FREE),
                new Seat('A', 3, SeatStatus.FREE),
                new Seat('A', 4, SeatStatus.FREE)
        );
        CinemaHall cinemaHall = new CinemaHall(1, 500, new ArrayList<>(seats));
        Cinema cinema = new Cinema("Cinema1", List.of(cinemaHall), Location.BERN);

        Film actionFilm = new Film("Action Film", Language.DE, List.of(Genre.ACTION), AgeRestriction.SIX, "Ein spannender Actionfilm", 100, "movie.jpg");
        Film comedyFilm = new Film("Comedy Film", Language.EN, List.of(Genre.COMEDY), AgeRestriction.NONE, "Ein spannender Comedyfilm", 120, "movie.jpg");
        Film dramaFilm = new Film("Drama Film", Language.FR, List.of(Genre.DRAMA), AgeRestriction.EIGHTEEN, "Ein spannender Dramafilm", 140, "blade_runner.jpg");
        Film dramaAndActionFilm = new Film("Drama & Action Film", Language.DE, List.of(Genre.ACTION, Genre.DRAMA), AgeRestriction.TWELVE, "Ein spannender Actionfilm", 120, "pulp_fiction.jpg");
        Film horrorFilm = new Film("Horror Film", Language.DE, List.of(Genre.HORROR), AgeRestriction.EIGHTEEN, "Ein spannender Horrorfilm", 120, "us.jpg");

        List<Screening> screenings = List.of(
                new Screening(cinemaHall, actionFilm, LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHall, dramaFilm, LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHall, comedyFilm, LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHall, dramaAndActionFilm, LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHall, horrorFilm, LocalTime.of(18, 0), LocalTime.of(20, 0))
        );

        // Add screenings to the hall
        screenings.forEach(cinemaHall::addScreening);

        // Init controller and observer pattern
        new LandingPageController(cinema, landingPageGUI); // this sets up filter handling and observers

        // Optionally pre-fill the GUI with all films initially (not required for MVC, but optional UX improvement)
        List<Film> allFilms = List.of(actionFilm, comedyFilm, dramaFilm, dramaAndActionFilm, horrorFilm);
        allFilms.forEach(landingPageGUI::addFilm);

        // Setup Stage
        stage.setTitle("OmniCinema");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
