package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.observer.ScreeningObservable;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LandingPageController {

    private final Cinema cinema;
    private final LandingPageGUI view;
    private final ScreeningObservable observable;
    private List<Screening> currentFilteredScreenings = new ArrayList<>();

    public LandingPageController(Cinema cinema, LandingPageGUI view) {
        this.cinema = cinema;
        this.view = view;
        this.observable = view.getObservable();

        view.setFilterHandlers(this::handleApplyFilters, this::handleResetFilters);
        currentFilteredScreenings = new ArrayList<>(cinema.getAllScreenings());
    }

    private void handleApplyFilters() {
        List<Screening> oldState = new ArrayList<>(currentFilteredScreenings);
        currentFilteredScreenings = new ArrayList<>(cinema.getAllScreenings());

        Genre genre = view.getSelectedGenre();
        Language language = view.getSelectedLanguage();
        Location location = view.getSelectedLocation();
        AgeRestriction age = view.getSelectedAgeRestriction();
        LocalDate date = view.getSelectedDate();

        if (genre != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByGenres(List.of(genre)));
        }
        if (language != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByLanguage(language));
        }
        if (location != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByLocation(location));
        }
        if (age != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByAgeRestriction(age));
        }
        if (date != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByDate(date));
        }

        observable.notifyObservers(oldState, currentFilteredScreenings);
    }

    private void handleResetFilters() {
        List<Screening> oldState = new ArrayList<>(currentFilteredScreenings);
        currentFilteredScreenings = new ArrayList<>(cinema.getAllScreenings());
        observable.notifyObservers(oldState, currentFilteredScreenings);
    }
}
