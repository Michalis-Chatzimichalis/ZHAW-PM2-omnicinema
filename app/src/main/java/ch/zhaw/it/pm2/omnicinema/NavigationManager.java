package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.controller.BookingController;
import ch.zhaw.it.pm2.omnicinema.controller.FilmDetailsController;
import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class NavigationManager {
    private final Stage primaryStage;
    private final List<Cinema> allCinemas;
    private final Scene landingPageScene;

    public NavigationManager(Stage primaryStage, List<Cinema> allCinemas, Scene landingPageScene) {
        this.primaryStage = primaryStage;
        this.allCinemas = allCinemas;
        this.landingPageScene = landingPageScene;
    }

    /**
     * Navigates to the specified target with an optional parameter.
     *
     * @param target the target to navigate to
     * @param param  the parameter for the target (can be null)
     * @throws IOException if an error occurs during navigation
     */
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

    /**
     * Navigates to the landing page.
     */
    public void navigateToLandingPage() {
        primaryStage.setScene(landingPageScene);
        primaryStage.show();
    }

    /**
     * Navigates to the film details page for the specified film.
     *
     * @param film the film to display details for
     * @throws IOException if an error occurs during navigation
     */
    public void navigateToFilmDetails(Film film) throws IOException {
        FilmDetailsController controller = new FilmDetailsController(film, this);
        Scene scene = controller.showFilmDetails(allCinemas);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Navigates to the booking page for the specified screening.
     *
     * @param screening the screening to book
     * @throws IOException if an error occurs during navigation
     */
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