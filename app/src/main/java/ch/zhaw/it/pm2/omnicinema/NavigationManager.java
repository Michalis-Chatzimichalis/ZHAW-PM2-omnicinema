package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.controller.BookingController;
import ch.zhaw.it.pm2.omnicinema.controller.FilmDetailsController;
import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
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

    public NavigationManager(Stage primaryStage, List<Cinema> allCinemas, Scene landingPageScene) {
        this.primaryStage = primaryStage;
        this.allCinemas = allCinemas;
        this.landingPageScene = landingPageScene;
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
                navigateToBooking((Screening) param);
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


    public void navigateToBooking(Screening screening) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/BookingViewGUI.fxml"));
        Scene bookingScene = new Scene(loader.load(), 1100, 750);
        BookingViewGUI view = loader.getController();
        view.setNavigationManager(this);
        view.setScreening(screening);
        BookingController controller = new BookingController(view, screening);
        controller.setupView();
        primaryStage.setScene(bookingScene);
        primaryStage.show();
    }


    public enum NavigationTarget {
        LANDING_PAGE,
        FILM_DETAILS,
        BOOKING
    }
}