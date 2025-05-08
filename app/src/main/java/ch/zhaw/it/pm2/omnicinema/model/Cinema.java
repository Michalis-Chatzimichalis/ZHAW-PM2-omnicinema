package ch.zhaw.it.pm2.omnicinema.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cinema {

    private String cinemaName;
    private List<CinemaHall> cinemaHalls;
    private Location location;

    public Cinema(String cinemaName, List<CinemaHall> cinemaHalls, Location location) {
        this.cinemaName = cinemaName;
        this.cinemaHalls = cinemaHalls;
        this.location = location;
    }

    /**
     * Gets all screenings.
     * @return a list of all screenings in the cinema
     */
    public List<Screening> getAllScreenings() {
        List<Screening> allScreenings = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            allScreenings.addAll(hall.getScreenings());
        }
        return allScreenings;
    }

    /**
     * Gets all films.
     * @return a list of all films in the cinema
     */
    public List<Film> getAllFilms() {
        List<Film> allFilms = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            for (Screening screening : hall.getScreenings()) {
                Film film = screening.getFilm();
                if (!allFilms.contains(film)) {
                    allFilms.add(film);
                }
            }
        }
        return allFilms;
    }

    /**
     * Finds screenings by film.
     * @param film the film title
     * @return the screenings of the given film
     */
    public List<Screening> findScreeningsByFilm(Film film){
        if (film == null) {
            throw new IllegalArgumentException("Film cannot be null.");
        }

        List<Screening> result = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            for (Screening screening : hall.getScreenings()) {
                if (screening.getFilm().equals(film)) {
                    result.add(screening);
                }
            }
        }
        return result;
    }

    /**
     * Finds screenings by location.
     * @param location the location to search for
     * @return a list of screenings that match the given location
     */
    public List<Screening> findScreeningsByLocation(Location location) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null.");
        }

        if (!this.location.equals(location)) {
            return new ArrayList<>(); // Return an empty list if the location doesn't match
        }

        List<Screening> result = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            result.addAll(hall.getScreenings());
        }
        return result;
    }

    /**
     *
     * @param date the date of the screening
     * @return the screenings of the given date
     */
    public List<Screening> findScreeningsByDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        List<Screening> result = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            for (Screening screening : hall.getScreenings()) {
                if (screening.getScreeningDate().equals(date) && screening.isScreeningInFuture()) {
                    result.add(screening);
                }
            }
        }
        return result;
    }

    /**
     * Finds screenings by genres.
     * @param genres the genres to search for
     * @return a list of screenings that match the given genres
     */
    public List<Screening> findScreeningsByGenres(List<Genre> genres) {
        if (genres == null || genres.isEmpty()) {
            throw new IllegalArgumentException("Genres cannot be null or empty.");
        }

        List<Screening> result = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            for (Screening screening : hall.getScreenings()) {
                for (Genre genre : genres) {
                    if (screening.getFilm().genres().contains(genre)) {
                        result.add(screening);
                        break; // Avoid adding the same screening multiple times
                    }
                }
            }
        }
        return result;
    }

    /**
     * Finds screenings by age restriction.
     * @param ageRestriction the age restriction to search for
     * @return a list of screenings that match the given age restriction
     */
    public List<Screening> findScreeningsByAgeRestriction(AgeRestriction ageRestriction) {
        if (ageRestriction == null) {
            throw new IllegalArgumentException("Age restriction cannot be null.");
        }

        List<Screening> result = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            for (Screening screening : hall.getScreenings()) {
                if (screening.getFilm().ageRestriction().equals(ageRestriction)) {
                    result.add(screening);
                }
            }
        }
        return result;
    }

    /**
     * Finds screenings by language.
     * @param language the language to search for
     * @return a list of screenings that match the given language
     */
    public List<Screening> findScreeningsByLanguage(Language language) {
        if (language == null) {
            throw new IllegalArgumentException("Language cannot be null.");
        }

        List<Screening> result = new ArrayList<>();
        for (CinemaHall hall : cinemaHalls) {
            for (Screening screening : hall.getScreenings()) {
                if (screening.getFilm().language().equals(language)) {
                    result.add(screening);
                }
            }
        }
        return result;
    }

    /**
     * Gets the cinema name.
     * @return the name of the cinema.
     */
    public String getName() {
        return cinemaName;
    }

    /**
     * Gets the cinema locations.
     * @return a list of cinema locations.
     */
    public String getLocation() {
        return location.toString();
    }
}
