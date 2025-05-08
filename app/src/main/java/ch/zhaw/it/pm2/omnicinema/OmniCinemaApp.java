package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.controller.FilmDetailsController;
import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.ui.FilmDetailsGUI;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class OmniCinemaApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Create model (CinemaHall (SeatingPlan), Cinemas, Films + Screenings)
        List<Seat> seatsCinemaHallBern1 = List.of(
                new Seat('A', 1, SeatStatus.FREE),
                new Seat('A', 2, SeatStatus.FREE),
                new Seat('A', 3, SeatStatus.FREE),
                new Seat('A', 4, SeatStatus.FREE)
        );

        List<Seat> seatsCinemaHallZurich2 = List.of(
                new Seat('A', 1, SeatStatus.FREE),
                new Seat('A', 2, SeatStatus.FREE),
                new Seat('A', 3, SeatStatus.FREE),
                new Seat('A', 4, SeatStatus.BOOKED),
                new Seat('B', 1, SeatStatus.FREE),
                new Seat('B', 2, SeatStatus.FREE),
                new Seat('B', 3, SeatStatus.FREE),
                new Seat('B', 4, SeatStatus.BOOKED)
        );

        CinemaHall cinemaHallBern = new CinemaHall(1, 500, new ArrayList<>(seatsCinemaHallBern1));
        CinemaHall cinemaHallZurich = new CinemaHall(2, 500, new ArrayList<>(seatsCinemaHallZurich2));
        Cinema cinemaBern = new Cinema("Cinema_BERN", List.of(cinemaHallBern), Location.BERN);
        Cinema cinemaZurich = new Cinema("Cinema_ZURICH", List.of(cinemaHallZurich), Location.ZURICH);

        Film actionFilm = new Film("Action Film", Language.DE, List.of(Genre.ACTION), AgeRestriction.SIX, "Ein spannender Actionfilm", 100, "inception.jpg");
        Film comedyFilm = new Film("Comedy Film", Language.EN, List.of(Genre.COMEDY), AgeRestriction.NONE, "Ein spannender Comedyfilm", 120, "us.jpg");
        Film dramaFilm = new Film("Drama Film", Language.FR, List.of(Genre.DRAMA), AgeRestriction.EIGHTEEN, "Ein spannender Dramafilm", 140, "batman.jpg");
        Film dramaAndActionFilm = new Film("Drama & Action Film", Language.DE, List.of(Genre.ACTION, Genre.DRAMA), AgeRestriction.TWELVE, "Ein spannender Actionfilm", 120, "avatar.jpg");
        Film horrorFilm = new Film("Horror Film", Language.DE, List.of(Genre.HORROR), AgeRestriction.EIGHTEEN, "Ein spannender Horrorfilm", 120, "untildawn.jpg");
        Film scifiFilm = new Film("SciFi Film", Language.IT, List.of(Genre.SCIFI), AgeRestriction.SIXTEEN, "Ein spannender Scifilm", 180, "alien.jpg");

        List<Screening> screeningsBern = List.of(
                new Screening(cinemaHallBern, actionFilm, LocalDate.of(2025, 5, 3), LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHallBern, dramaFilm, LocalDate.of(2025, 5, 2), LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHallBern, comedyFilm, LocalDate.of(2025, 5, 5), LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHallBern, dramaAndActionFilm, LocalDate.of(2025, 6, 3), LocalTime.of(18, 0), LocalTime.of(20, 0)),
                new Screening(cinemaHallBern, horrorFilm, LocalDate.of(2025, 5, 4), LocalTime.of(18, 0), LocalTime.of(20, 0))
        );

        List<Screening> screeningsZurich = List.of(
                new Screening(cinemaHallZurich, scifiFilm, LocalDate.of(2025, 6, 3), LocalTime.of(15, 0), LocalTime.of(18, 0)),
                new Screening(cinemaHallZurich, dramaFilm, LocalDate.of(2025, 5, 4), LocalTime.of(18, 0), LocalTime.of(20, 0))
        );

        // Add screenings to the hall
        screeningsBern.forEach(cinemaHallBern::addScreening);
        screeningsZurich.forEach(cinemaHallZurich::addScreening);

        // Add all cinemas to a list
        List<Cinema> cinemas = List.of(cinemaBern, cinemaZurich);

        // Initialize NavigationManager

        // Load Landing Page GUI
        FXMLLoader landingPageLoader = new FXMLLoader(Thread.currentThread().getContextClassLoader().getResource("LandingPageGUI.fxml"));
        Scene landingPageScene = new Scene(landingPageLoader.load(), 1100, 750);
        LandingPageGUI landingPageGUI = landingPageLoader.getController();
        LandingPageController landingPageController = new LandingPageController(cinemas, landingPageGUI);
        NavigationManager nav = new NavigationManager(stage, cinemas, landingPageScene, landingPageGUI);
        landingPageGUI.setNavigationManager(nav);
        FilmDetailsGUI filmDetailsGUI = new FilmDetailsGUI(actionFilm);
        FilmDetailsController filmDetailsController = new FilmDetailsController(actionFilm, nav);
        Scene filmScene = filmDetailsController.showFilmDetails(cinemas);


        stage.setScene(landingPageScene);
        stage.setTitle("OmniCinema");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}