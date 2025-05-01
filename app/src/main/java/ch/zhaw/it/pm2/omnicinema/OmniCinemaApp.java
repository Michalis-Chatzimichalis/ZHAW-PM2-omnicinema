package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class OmniCinemaApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the FXML file
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/BookingViewGUI.fxml"));
        Parent root = loader.load();

        // Create sample data for CinemaHall and Screening
        List<Seat> seats = new ArrayList<>();
        for (char row = 'A'; row <= 'D'; row++) {
            for (int col = 1; col <= 10; col++) {
                seats.add(new Seat(row, col, SeatStatus.FREE)); // All seats available
            }
            CinemaHall cinemaHall = new CinemaHall(1, seats.size(), seats);
            Film sampleFilm = new Film("Sample Movie", Language.DE, List.of(Genre.ACTION), AgeRestriction.TWELVE,"Sample movie", 120);
            Screening screening = new Screening(cinemaHall,sampleFilm, LocalTime.of(18,0), LocalTime.of(20,0));
            // Pass the Screening object to the controller
            BookingViewGUI controller = loader.getController();
            controller.initializeWith(screening);

            // Set up the stage
            primaryStage.setTitle("OmniCinema Booking");
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        }
    }

        public static void main (String[]args){
            launch(args);
        }
}