package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.ui.NavigationManager;
import javafx.scene.Scene;

import java.util.List;

public class FilmDetailsService {
    private final ch.zhaw.it.pm2.omnicinema.ui.FilmDetailsController view;


    public FilmDetailsService(Film film, NavigationManager navigationManager) {
        this.view = new ch.zhaw.it.pm2.omnicinema.ui.FilmDetailsController(film);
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