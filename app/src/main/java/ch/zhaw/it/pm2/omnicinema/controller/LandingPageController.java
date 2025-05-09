package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.observer.ScreeningObservable;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LandingPageController {

    private final List<Cinema> cinemas;
    private final LandingPageGUI view;
    private final ScreeningObservable observable;
    private List<Screening> currentFilteredScreenings = new ArrayList<>();

    public LandingPageController(List<Cinema> cinemas, LandingPageGUI view, NavigationManager navManager) {
        this.cinemas = cinemas;
        this.view = view;
        this.observable = view.getObservable();
        this.view.setNavigationManager(navManager);

        view.setFilterHandlers(this::handleApplyFilters, this::handleResetFilters);
        currentFilteredScreenings = getAllScreeningsFromAllCinemas();

        observable.notifyObservers(List.of(), currentFilteredScreenings);
    }

    private List<Screening> getAllScreeningsFromAllCinemas() {
        List<Screening> all = new ArrayList<>();
        for (Cinema cinema : cinemas) {
            all.addAll(cinema.getAllScreenings());
        }
        return all;
    }

    private void handleApplyFilters() {
        List<Screening> oldState = new ArrayList<>(currentFilteredScreenings);
        currentFilteredScreenings = getAllScreeningsFromAllCinemas();

        List<Genre> genres = view.getSelectedGenre();
        Language language = view.getSelectedLanguage();
        Location location = view.getSelectedLocation();
        AgeRestriction age = view.getSelectedAgeRestriction();
        LocalDate date = view.getSelectedDate();

        if (!genres.isEmpty()) {
            List<Screening> genreFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                genreFiltered.addAll(cinema.findScreeningsByGenres(genres));
            }
            currentFilteredScreenings.retainAll(genreFiltered);
        }

        if (language != null) {
            List<Screening> langFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                langFiltered.addAll(cinema.findScreeningsByLanguage(language));
            }
            currentFilteredScreenings.retainAll(langFiltered);
        }

        if (location != null) {
            List<Screening> locationFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                locationFiltered.addAll(cinema.findScreeningsByLocation(location));
            }
            currentFilteredScreenings.retainAll(locationFiltered);
        }

        if (age != null) {
            List<Screening> ageFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                ageFiltered.addAll(cinema.findScreeningsByAgeRestriction(age));
            }
            currentFilteredScreenings.retainAll(ageFiltered);
        }

        if (date != null) {
            List<Screening> dateFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                dateFiltered.addAll(cinema.findScreeningsByDate(date));
            }
            currentFilteredScreenings.retainAll(dateFiltered);
        }

        observable.notifyObservers(oldState, currentFilteredScreenings);
    }

    private void handleResetFilters() {
        List<Screening> oldState = new ArrayList<>(currentFilteredScreenings);
        currentFilteredScreenings = getAllScreeningsFromAllCinemas();
        observable.notifyObservers(oldState, currentFilteredScreenings);
    }
}