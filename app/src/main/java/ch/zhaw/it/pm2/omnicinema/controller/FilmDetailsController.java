package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.ui.FilmDetailsGUI;
import javafx.scene.Scene;

public class FilmDetailsController {
    private final FilmDetailsGUI view;

    public FilmDetailsController(Film film) {
        this.view = new FilmDetailsGUI(film);
    }

    public Scene showFilmDetails() {
        return view.viewFilmDetails();
    }
}
