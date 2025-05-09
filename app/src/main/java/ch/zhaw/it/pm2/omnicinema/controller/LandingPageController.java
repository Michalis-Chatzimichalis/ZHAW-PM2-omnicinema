package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.observer.BaseObservable;
import ch.zhaw.it.pm2.omnicinema.observer.Observable;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LandingPageController {

    private final List<Cinema> cinemas;
    //private final LandingPageGUI view;
    private final Observable<List<Screening>> observable = new BaseObservable<>();
    private List<Screening> currentFilteredScreenings = new ArrayList<>();

    public LandingPageController(List<Cinema> cinemas, LandingPageGUI view, NavigationManager navManager) {
        this.cinemas = cinemas;
        //this.view = view;
        //this.view.setNavigationManager(navManager);

        //view.setFilterHandlers(this::handleApplyFilters, this::handleResetFilters);
        setCurrentFilteredScreenings(getAllScreeningsFromAllCinemas());

        //observable.notifyObservers(List.of(), currentFilteredScreenings);
    }

    public Observable<List<Screening>> getObservable() {
        return observable;
    }

    private List<Screening> getAllScreeningsFromAllCinemas() {
        List<Screening> all = new ArrayList<>();
        for (Cinema cinema : cinemas) {
            all.addAll(cinema.getAllScreenings());
        }
        return all;
    }

    private void setCurrentFilteredScreenings(List<Screening> filteredScreenings) {
        ArrayList<Screening> oldState = new ArrayList<>(currentFilteredScreenings);
        this.currentFilteredScreenings = filteredScreenings;
        observable.notifyObservers(oldState, currentFilteredScreenings);
    }

    public void handleApplyFilters(List<Genre> genres, Language language, Location location, AgeRestriction age, LocalDate date) {
        List<Screening> filteredScreenings = getAllScreeningsFromAllCinemas();

        // List<Genre> genres = view.getSelectedGenre();
        // Language language = view.getSelectedLanguage();
        // Location location = view.getSelectedLocation();
        // AgeRestriction age = view.getSelectedAgeRestriction();
        // LocalDate date = view.getSelectedDate();

        if (!genres.isEmpty()) {
            List<Screening> genreFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                genreFiltered.addAll(cinema.findScreeningsByGenres(genres));
            }
            filteredScreenings.retainAll(genreFiltered);
        }

        if (language != null) {
            List<Screening> langFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                langFiltered.addAll(cinema.findScreeningsByLanguage(language));
            }
            filteredScreenings.retainAll(langFiltered);
        }

        if (location != null) {
            List<Screening> locationFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                locationFiltered.addAll(cinema.findScreeningsByLocation(location));
            }
            filteredScreenings.retainAll(locationFiltered);
        }

        if (age != null) {
            List<Screening> ageFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                ageFiltered.addAll(cinema.findScreeningsByAgeRestriction(age));
            }
            filteredScreenings.retainAll(ageFiltered);
        }

        if (date != null) {
            List<Screening> dateFiltered = new ArrayList<>();
            for (Cinema cinema : cinemas) {
                dateFiltered.addAll(cinema.findScreeningsByDate(date));
            }
            filteredScreenings.retainAll(dateFiltered);
        }

        this.setCurrentFilteredScreenings(filteredScreenings);
    }

    public void handleResetFilters() {
        this.setCurrentFilteredScreenings(getAllScreeningsFromAllCinemas());
    }

    public List<Screening> getCurrentFilteredScreenings() {
        return currentFilteredScreenings;
    }
}