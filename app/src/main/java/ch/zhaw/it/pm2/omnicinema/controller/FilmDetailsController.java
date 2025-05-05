package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.ui.FilmDetailsGUI;
import javafx.scene.Scene;

import java.util.List;

public class FilmDetailsController {
    private final FilmDetailsGUI view;

    public FilmDetailsController(Film film) {
        this.view = new FilmDetailsGUI(film);
    }

    public Scene showFilmDetails(List<Cinema> allCinemas) {
        return view.viewFilmDetails(allCinemas);
    }
}
