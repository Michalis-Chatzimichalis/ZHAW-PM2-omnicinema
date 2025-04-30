package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.*;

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

    /**
     * Filter screenings based on the given criteria.
     * @param location Filtered location
     * @param genres Filtered Genre/s
     * @param date Filtered date
     * @param ageRestriction Filtered age restriction
     * @param language Filtered language
     */
    public void filterScreenings(Film film, Location location, List<Genre> genres, LocalDate date, AgeRestriction ageRestriction, Language language) {
        if (currentFilteredScreenings == null) {
            currentFilteredScreenings = new ArrayList<>(cinema.getAllScreenings());
        }

        currentFilteredScreenings.retainAll(cinema.findScreeningsByFilm(film));
        currentFilteredScreenings.retainAll(cinema.findScreeningsByLocation(location));
        currentFilteredScreenings.retainAll(cinema.findScreeningsByGenres(genres));
        currentFilteredScreenings.retainAll(cinema.findScreeningsByDate(date));
        currentFilteredScreenings.retainAll(cinema.findScreeningsByAgeRestriction(ageRestriction));
        currentFilteredScreenings.retainAll(cinema.findScreeningsByLanguage(language));

        if (currentFilteredScreenings.isEmpty()) {
            view.showNoResultsFound();
        } else {
            view.displayScreenings(currentFilteredScreenings);
        }
    }

    /**
     * Resets the filters and shows all screenings.
     */
    public void resetFilters() {
        currentFilteredScreenings = null;
    }
}
