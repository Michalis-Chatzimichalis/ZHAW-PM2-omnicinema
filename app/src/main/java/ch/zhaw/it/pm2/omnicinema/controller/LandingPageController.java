package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.layout.GridPane;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("LanguageDetectionInspection")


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
     * @param location Filtered location
     * @param genres Filtered Genre/s
     * @param date Filtered date
     * @param ageRestriction Filtered age restriction
     * @param language Filtered language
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

        if (currentFilteredScreenings.isEmpty()) {
            view.showNoResultsFound();
        } else {
            view.displayScreenings(currentFilteredScreenings);
        }
    }



    /**
     * Resets the filters and shows all screenings.

     public void resetFilters() {
     genreFilter.getSelectionModel().clearSelection();
     languageFilter.getSelectionModel().clearSelection();
     locationFilter.getSelectionModel().clearSelection();
     ageRestrictionFilter.getSelectionModel().clearSelection();
     dateFilter.setValue(null);

     currentFilteredScreenings = new ArrayList<>(cinema.getAllScreenings());
     view.displayScreenings(currentFilteredScreenings);
     }
     */


    public void resetFilters() {
        genreFilter.setValue(null);
        languageFilter.setValue(null);
        locationFilter.setValue(null);
        ageRestrictionFilter.setValue(null);
        dateFilter.setValue(null);
    }

    /*
    public void resetFilters() {
        genreFilter.getSelectionModel().clearSelection();
        genreFilter.setValue(null);

        languageFilter.getSelectionModel().clearSelection();
        languageFilter.setValue(null);

        locationFilter.getSelectionModel().clearSelection();
        locationFilter.setValue(null);

        ageRestrictionFilter.getSelectionModel().clearSelection();
        ageRestrictionFilter.setValue(null);

        dateFilter.setValue(null);

        currentFilteredScreenings = null;
    }

     */
}
