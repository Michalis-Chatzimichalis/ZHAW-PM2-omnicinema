package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

public class FilmDetailsServiceTest {

    List<Cinema> initCinemas() {
        Cinema cinema1 = mock(Cinema.class);
        Cinema cinema2 = mock(Cinema.class);
        Cinema cinema3 = mock(Cinema.class);
        Cinema cinema4 = mock(Cinema.class);
        Cinema cinema5 = mock(Cinema.class);

        return List.of(cinema1, cinema2, cinema3, cinema4, cinema5);
    }

    List<CinemaHall> initCinemaHalls() {
        CinemaHall hall1 = mock(CinemaHall.class);
        CinemaHall hall2 = mock(CinemaHall.class);
        CinemaHall hall3 = mock(CinemaHall.class);
        return List.of(hall1, hall2, hall3);
    }

    List<Screening> initScreenings() {
        Film film = mock(Film.class);
        CinemaHall hall1 = mock(CinemaHall.class);
        CinemaHall hall2 = mock(CinemaHall.class);
        Screening screening1 = new Screening(hall1, film, LocalDate.now(), LocalTime.now(), LocalTime.now().plusHours(2));
        Screening screening2 = new Screening(hall2, film, LocalDate.now(), LocalTime.now().plusHours(3), LocalTime.now().plusHours(5));
        return List.of(screening1, screening2);
    }

    /**
     * Test case: TF_FDS_01
     * Description: Test the grouping of cinemas by location.
     */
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

    /**
     * Test case: TF_FDS_02
     * Description: Test the grouping of cinemas with an empty list.
     */
    @Test
    void testEmptyList() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = new ArrayList<>();
        Map<String, List<Cinema>> grouped = service.groupCinemasByLocation(cinemas);
        assert (grouped.isEmpty());
    }

    /**
     * Test case: TF_FDS_03
     * Description: Test the grouping of cinemas with a null list.
     */
    @Test
    void testNullList() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = null;
        assertThrows(NullPointerException.class, () -> service.groupCinemasByLocation(cinemas));
    }

    /**
     * Test case: TF_FDS_04
     * Description: Test the sorting of screenings by date and time.
     */
    @Test
    void testSortedScreenings() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = initCinemas();
        Cinema cinema = cinemas.get(0);
        List<Screening> screenings = initScreenings();
        List<Screening> sorted = service.getAvailableScreeningsSorted(cinema, screenings.get(0).getFilm());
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

    /**
     * Test case: TF_FDS_05
     * Description: Test the sorting of screenings with an empty list.
     */
    @Test
    void testEmptyScreenings() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = initCinemas();
        Cinema cinema = cinemas.get(0);
        List<Screening> screenings = new ArrayList<>();
        assertThrows(NoSuchElementException.class, () -> service.getAvailableScreeningsSorted(cinema, screenings.get(0).getFilm()));
    }

    /**
     * Test case: TF_FDS_06
     * Description: Test the sorting of screenings with a null list.
     */
    @Test
    void testNullScreenings() {
        FilmDetailsService service = new FilmDetailsService();
        List<Cinema> cinemas = initCinemas();
        Cinema cinema = cinemas.get(0);
        List<Screening> screenings = null;
        assertThrows(NullPointerException.class, () -> service.getAvailableScreeningsSorted(cinema, screenings.get(0).getFilm()));
    }
}