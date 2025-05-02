package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class LandingPageController {

    private Cinema cinema;
    private LandingPageGUI view;
    private List<Screening> currentFilteredScreenings;


    public LandingPageController(Cinema cinema, LandingPageGUI view) {
        this.cinema = cinema;
        this.view = view;
    }

    @FXML
    private ComboBox<Genre> genreFilter;

    @FXML
    private ComboBox<Language> languageFilter;

    @FXML
    private ComboBox<Location> locationFilter;

    @FXML
    private ComboBox<AgeRestriction> ageRestrictionFilter;

    @FXML
    private DatePicker dateFilter;

    /**
     * Filter screenings based on the given criteria.
     *
     * @param location       Filtered location
     * @param genres         Filtered Genre/s
     * @param date           Filtered date
     * @param ageRestriction Filtered age restriction
     * @param language       Filtered language
     */
    public void filterScreenings(Film film, Location location, List<Genre> genres,
                                 LocalDate date, AgeRestriction ageRestriction, Language language) {

        currentFilteredScreenings = new ArrayList<>(cinema.getAllScreenings());

        if (film != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByFilm(film));
        }
        if (location != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByLocation(location));
        }
        if (genres != null && !genres.isEmpty()) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByGenres(genres));
        }
        if (date != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByDate(date));
        }
        if (ageRestriction != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByAgeRestriction(ageRestriction));
        }
        if (language != null) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByLanguage(language));
        }
    }

    public void resetFilters() {
        genreFilter.setValue(null);
        languageFilter.setValue(null);
        locationFilter.setValue(null);
        ageRestrictionFilter.setValue(null);
        dateFilter.setValue(null);
    }
}
