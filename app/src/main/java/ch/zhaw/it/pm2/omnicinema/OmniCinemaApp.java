package ch.zhaw.it.pm2.omnicinema;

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
        FXMLLoader fxmlLoader = new FXMLLoader(Thread.currentThread().getContextClassLoader().getResource("LandingPageGUI.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1100, 750);
        stage.setTitle("OmniCinema");
        stage.setScene(scene);
        stage.show();
        List<CinemaHall> cinemaHallList = new ArrayList<>(1);
        List<Seat> seats = new ArrayList<>();
        seats.add(new Seat('A',1,SeatStatus.FREE));
        seats.add(new Seat('A',2,SeatStatus.FREE));
        seats.add(new Seat('A',3,SeatStatus.FREE));
        seats.add(new Seat('A',4,SeatStatus.FREE));
        CinemaHall cinemaHall1 = new CinemaHall(1,500, seats);
        cinemaHallList.add(cinemaHall1);
        Cinema cinema = new Cinema("Cinema1", cinemaHallList,Location.BERN);
        Film actionFilm = new Film("Action Film", Language.DE, List.of(Genre.ACTION), AgeRestriction.SIX, "Ein spannender Actionfilm", 100, "movie.jpg");
        Film comedyFilm = new Film("Comedy Film", Language.EN, List.of(Genre.COMEDY), AgeRestriction.NONE, "Ein spannender Comedyfilm", 120, "movie.jpg");
        Film dramaFilm = new Film("Drama Film", Language.FR, List.of(Genre.DRAMA), AgeRestriction.EIGHTEEN, "Ein spannender Dramafilm", 140, "blade_runner.jpg");
        Film dramaAndActionFilm = new Film("Drama & Action Film", Language.DE, List.of(Genre.ACTION, Genre.DRAMA), AgeRestriction.TWELVE, "Ein spannender Actionfilm", 120, "pulp_fiction.jpg");
        Film horrorFilm = new Film("Horror Film", Language.DE, List.of(Genre.HORROR), AgeRestriction.EIGHTEEN, "Ein spannender Actionfilm", 120, "us.jpg");

        Screening screening1 = new Screening(cinemaHall1,actionFilm, LocalTime.of(18,0),LocalTime.of(20,0));
        Screening screening2 = new Screening(cinemaHall1,dramaFilm, LocalTime.of(18,0),LocalTime.of(20,0));
        Screening screening3 = new Screening(cinemaHall1,comedyFilm, LocalTime.of(18,0),LocalTime.of(20,0));
        Screening screening4 = new Screening(cinemaHall1, dramaAndActionFilm, LocalTime.of(18,0),LocalTime.of(20,0));
        Screening screening5 = new Screening(cinemaHall1, horrorFilm, LocalTime.of(18,0),LocalTime.of(20,0));

        cinemaHall1.addScreening(screening1);
        cinemaHall1.addScreening(screening2);
        cinemaHall1.addScreening(screening3);
        cinemaHall1.addScreening(screening4);
        cinemaHall1.addScreening(screening5);


        LandingPageGUI landingPageGUI = fxmlLoader.getController();
        landingPageGUI.initialize(cinema);

        landingPageGUI.addFilm(actionFilm);
        landingPageGUI.addFilm(comedyFilm);
        landingPageGUI.addFilm(dramaFilm);
        landingPageGUI.addFilm(dramaAndActionFilm);
        landingPageGUI.addFilm(horrorFilm);

    }

    public static void main(String[] args) {
        launch();
    }
}