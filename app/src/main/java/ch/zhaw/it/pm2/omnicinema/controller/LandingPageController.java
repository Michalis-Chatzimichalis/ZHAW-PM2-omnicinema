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
    public void filterScreenings(Location location, List<Genre> genres, LocalDate date, AgeRestriction ageRestriction, Language language) {
        if (currentFilteredScreenings == null) {
            currentFilteredScreenings = new ArrayList<>();
            currentFilteredScreenings.addAll(cinema.getAllScreenings());
        }

        if (isValidLocation(location)) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByLocation(location));
        }

        if (isValidGenre(genres)) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByGenres(genres));
        }

        if (isValidDate(date)) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByDate(date));
        }

        if (isValidAgeRestriction(ageRestriction)) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByAgeRestriction(ageRestriction));
        }

        if (isValidLocation(location)) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByLanguage(language));
        }

        if(isValidLanguage(language)) {
            currentFilteredScreenings.retainAll(cinema.findScreeningsByLanguage(language));
        }

        if (currentFilteredScreenings.isEmpty()) {
            view.showNoResultsFound();
        } else {
            view.displayScreenings(currentFilteredScreenings);
        }
    }

    public void resetFilters() {
        currentFilteredScreenings = null; // Reset the filtered screenings
    }

    private boolean isValidDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        LocalDate currentDate = LocalDate.now();
        return date.isAfter(currentDate);
    }

    private boolean isValidGenre(List<Genre> genres) {
        if (genres == null || genres.isEmpty()) {
            return false;
        }
        Genre[] validGenres = Genre.values();
        for (Genre genre : genres) {
            boolean isValid = false;
            for (Genre validGenre : validGenres) {
                if (genre == validGenre) {
                    isValid = true;
                    break;
                }
            }
            if (!isValid) {
                return false;
            }
        }
        return true;
    }

    private boolean isValidLocation(Location location) {
        if (location == null) {
            return false;
        }
        for (Location loc : Location.values()) {
            if (loc == location) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidAgeRestriction(AgeRestriction ageRestriction) {
        if (ageRestriction == null) {
            return false;
        }
        for (AgeRestriction restriction : AgeRestriction.values()) {
            if (restriction == ageRestriction) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidLanguage(Language language) {
        if (language == null) {
            return false;
        }
        for (Language lang : Language.values()) {
            if (lang == language) {
                return true;
            }
        }
        return false;
    }
}
