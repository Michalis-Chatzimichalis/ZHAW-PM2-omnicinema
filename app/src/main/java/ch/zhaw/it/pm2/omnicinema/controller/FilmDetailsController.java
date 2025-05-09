package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.ui.FilmDetailsGUI;
import javafx.scene.Scene;

import java.util.List;

public class FilmDetailsController {
    private final FilmDetailsGUI view;


    public FilmDetailsController(Film film, NavigationManager navigationManager) {
        this.view = new FilmDetailsGUI(film);
        this.view.setNavigationManager(navigationManager);
    }

    /**
     * Shows all relevant film details in the GUI
     * @param allCinemas needs all cinemas as a parameter, because viewFilmDetails needs to iterate through all of them
     *                   to display screenings
     * @return Scene of the FIlmDetailsGUI so switching between views is possible/easier.
     */
    public Scene showFilmDetails(List<Cinema> allCinemas) {
        return view.viewFilmDetails(allCinemas);
    }
}