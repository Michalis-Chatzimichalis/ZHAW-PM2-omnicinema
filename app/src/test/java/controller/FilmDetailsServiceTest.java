package controller;

import ch.zhaw.it.pm2.omnicinema.controller.FilmDetailsService;
import ch.zhaw.it.pm2.omnicinema.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.mockito.Mockito.mock;

public class FilmDetailsServiceTest {

    List<Cinema> initCinemas() {
        Cinema cinema1 = new Cinema("Cineplex", new ArrayList<>(List.of(mock(CinemaHall.class))), Location.BERN);
        Cinema cinema2 = new Cinema("Cinedome", new ArrayList<>(List.of(mock(CinemaHall.class))), Location.BERN);
        Cinema cinema3 = new Cinema("Abaton", new ArrayList<>(List.of(mock(CinemaHall.class))), Location.ZURICH);
        Cinema cinema4 = new Cinema("Corso", new ArrayList<>(List.of(mock(CinemaHall.class))), Location.ZURICH);
        Cinema cinema5 = new Cinema("RiffRaff", new ArrayList<>(List.of(mock(CinemaHall.class))), Location.WETZIKON);

        return List.of(cinema1, cinema2, cinema3, cinema4, cinema5);
    }

    List<CinemaHall> initCinemaHalls() {
        CinemaHall hall1 = new CinemaHall(1, 10, new ArrayList<>(List.of(new Seat('A', 1, SeatStatus.FREE))));
        CinemaHall hall2 = new CinemaHall(2, 20, new ArrayList<>(List.of(new Seat('B', 1, SeatStatus.FREE))));
        CinemaHall hall3 = new CinemaHall(3, 30, new ArrayList<>(List.of(new Seat('C', 1, SeatStatus.FREE))));
        CinemaHall hall4 = new CinemaHall(4, 40, new ArrayList<>(List.of(new Seat('D', 1, SeatStatus.FREE))));
        CinemaHall hall5 = new CinemaHall(5, 50, new ArrayList<>(List.of(new Seat('E', 1, SeatStatus.FREE))));
        return List.of(hall1, hall2, hall3);
    }

    List<Screening> initScreenings() {
        Film film = mock(Film.class);
        CinemaHall hall1 = new CinemaHall(1, 10, new ArrayList<>(List.of(new Seat('A', 1, SeatStatus.FREE))));
        CinemaHall hall2 = new CinemaHall(2, 20, new ArrayList<>(List.of(new Seat('B', 1, SeatStatus.FREE))));
        Screening screening1 = new Screening(hall1, film, LocalDate.now(), LocalTime.now(), LocalTime.now().plusHours(2));
        Screening screening2 = new Screening(hall2, film, LocalDate.now(), LocalTime.now().plusHours(3), LocalTime.now().plusHours(5));
        return List.of(screening1, screening2);
    }

    @Test
    void testCorrectGrouping() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = initCinemas();
        Map<String, List<Cinema>> grouped = service.groupCinemasByLocation(cinemas);
        for (String location : grouped.keySet()) {
            List<Cinema> cinemasInLocation = grouped.get(location);
            for (Cinema cinema : cinemasInLocation) {
                assert (cinema.getLocation().equals(location));
            }
        }
    }

    @Test
    void testEmptyList() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = new ArrayList<>();
        Map<String, List<Cinema>> grouped = service.groupCinemasByLocation(cinemas);
        assert (grouped.isEmpty());
    }

    @Test
    void testNullList() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = null;
        try {
            Map<String, List<Cinema>> grouped = service.groupCinemasByLocation(cinemas);
        } catch (NullPointerException e) {
            assert (true);
        }
    }

    @Test
    void testSortedScreenings() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = initCinemas();
        Cinema cinema = cinemas.getFirst();
        List<Screening> screenings = initScreenings();
        List<Screening> sorted = service.getAvailableScreeningsSorted(cinema, screenings.getFirst().getFilm());
        for (int i = 0; i < sorted.size() - 1; i++) {
            Screening screening1 = sorted.get(i);
            Screening screening2 = sorted.get(i + 1);
            if (screening1.getScreeningDate().equals(screening2.getScreeningDate())) {
                assert (screening1.getScreeningTime().isBefore(screening2.getScreeningTime()));
            } else {
                assert (screening1.getScreeningDate().isBefore(screening2.getScreeningDate()));
            }
        }
    }

    @Test
    void testEmptyScreenings() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = initCinemas();
        Cinema cinema = cinemas.getFirst();
        List<Screening> screenings = new ArrayList<>();
        try {
            List<Screening> sorted = service.getAvailableScreeningsSorted(cinema, screenings.getFirst().getFilm());
        } catch (NoSuchElementException e) {
            assert (true);
        }
    }

    @Test
    void testNullScreenings() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = initCinemas();
        Cinema cinema = cinemas.getFirst();
        List<Screening> screenings = null;
        try {
            List<Screening> sorted = service.getAvailableScreeningsSorted(cinema, screenings.getFirst().getFilm());
        } catch (NullPointerException e) {
            assert (true);
        }
    }
}
