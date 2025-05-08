package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.controller.BookingController;
import ch.zhaw.it.pm2.omnicinema.controller.FilmDetailsController;
import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Objects;

public class NavigationManager {
    private final Stage primaryStage;
    private final List<Cinema> allCinemas;
    private final Scene landingPageScene;
    private final LandingPageGUI landingPageGUI;

    public NavigationManager(Stage primaryStage, List<Cinema> allCinemas, Scene landingPageScene, LandingPageGUI landingPageGUI) {
        this.primaryStage = primaryStage;
        this.allCinemas = allCinemas;
        this.landingPageScene = landingPageScene;
        this.landingPageGUI = landingPageGUI;
    }

    public void navigateTo(NavigationTarget target, Object param) throws IOException {
        switch (target) {
            case LANDING_PAGE:
                navigateToLandingPage();
                break;
            case FILM_DETAILS:
                navigateToFilmDetails((Film) param);
                break;
            case BOOKING:
                navigateToBooking();
                break;
            default:
                throw new IllegalArgumentException("Unknown navigation target: " + target);
        }
    }

    public void navigateToLandingPage() {
        primaryStage.setScene(landingPageScene);
        primaryStage.show();
    }


    public void navigateToFilmDetails(Film film) throws IOException {
        FilmDetailsController controller = new FilmDetailsController(film, this);
        Scene scene = controller.showFilmDetails(allCinemas);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    public void navigateToBooking() throws IOException {
        // to do: implement booking navigation
        // method to actually show or return a scene is missing
        System.out.println("Booking navigation not implemented yet.");
    }

    public enum NavigationTarget {
        LANDING_PAGE,
        FILM_DETAILS,
        BOOKING
    }
}