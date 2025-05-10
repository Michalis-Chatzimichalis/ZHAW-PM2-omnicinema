package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.model.Screening;

import java.util.*;
import java.util.stream.Collectors;


public class FilmDetailsService {

    /**
     * Groups cinemas by their location.
     *
     * @param cinemas List of all cinemas
     * @return Map with location as key and list of cinemas in that location as value
     */
    public Map<String, List<Cinema>> groupCinemasByLocation(List<Cinema> cinemas) {
        Map<String, List<Cinema>> grouped = new HashMap<>();
        for (Cinema cinema : cinemas) {
            grouped.computeIfAbsent(cinema.getLocation(), k -> new ArrayList<>()).add(cinema);
        }
        return grouped;
    }

    /**
     * Returns available screenings for the given film in the specified cinema, sorted by date and time.
     *
     * @param cinema The cinema to search in
     * @param film   The film to search for
     * @return Sorted list of available screenings
     */
    public List<Screening> getAvailableScreeningsSorted(Cinema cinema, Film film) {
        return cinema.findScreeningsByFilm(film).stream()
                .filter(s -> s.getNrOfAvailableSeats() > 0)
                .sorted(Comparator.comparing(Screening::getScreeningDate)
                        .thenComparing(Screening::getScreeningTime))
                .collect(Collectors.toList());
    }
}
