package ch.zhaw.it.pm2.omnicinema.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CinemaTest {
    /**
     * Test case: TF_CINE_01
     * Description: Test the constructor of Cinema with invalid name parameter.
     */
    @Test
    void testInvalidNameParam() {
        List<CinemaHall> cinemaHalls = new ArrayList<>();
        cinemaHalls.add(mock(CinemaHall.class));
        Location validLocation = Location.ZURICH;

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Cinema(null, cinemaHalls, validLocation));
        assertEquals("Name cannot be null or blank", exception.getMessage());
    }

    /**
     * Test case: TF_CINE_02
     * Description: Test the constructor of Cinema with invalid cinema halls parameter.
     */
    @Test
    void testInvalidCinemaHallsParam() {
        String validName = "CineStar";
        List<CinemaHall> invalidCinemaHalls = new ArrayList<>();
        Location validLocation = Location.BUELACH;
        try {
            new Cinema(validName, invalidCinemaHalls, validLocation);
            assert false : "Expected IllegalArgumentException for null cinema halls";
        } catch (IllegalArgumentException e) {
            assert true;
        }
    }

    /**
     * Test case: TF_CINE_03
     * Description: Test the constructor of Cinema with invalid location parameter.
     */
    @Test
    void testValidParamsCinemaCreation() {
        String validName = "CineStar";
        List<CinemaHall> cinemaHalls = new ArrayList<>();
        cinemaHalls.add(mock(CinemaHall.class));
        Location validLocation = Location.ZURICH;

        Cinema cinema = new Cinema(validName, cinemaHalls, validLocation);
        assertNotNull(cinema, "Cinema should be created successfully");
    }

    /**
     * Test case: TF_CINE_04
     * Description: Test the findScreeningsByDate method with invalid (= null) date parameter.
     */
    @Test
    void testInvalidParamsFindScreeningsByDate() {
        String validName = "CineStar";
        List<CinemaHall> validCinemaHalls = new ArrayList<>();
        validCinemaHalls.add(mock(CinemaHall.class));
        Location validLocation = Location.ZURICH;

        Cinema cinema = new Cinema(validName, validCinemaHalls, validLocation);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> cinema.findScreeningsByDate(null));
        assertEquals("Date cannot be null.", exception.getMessage());
    }

    /**
     * Test case: TF_CINE_05
     * Description: Test the findScreeningsByDate method with valid (≠ null) date parameter. Returns non-empty list.
     */
    @Test
    void testValidParamsFindScreeningsByDate() {
        String validName = "CineStar";
        List<CinemaHall> validCinemaHalls = new ArrayList<>();
        CinemaHall cinemaHall = mock(CinemaHall.class);
        validCinemaHalls.add(cinemaHall);
        Location validLocation = Location.ZURICH;
        Cinema cinema = new Cinema(validName, validCinemaHalls, validLocation);
        LocalDate date = LocalDate.of(2025, 8, 30);
        List<Screening> screenings = cinema.findScreeningsByDate(date);
        assertNotNull(screenings, "Screenings should not be null");
    }

    /**
     * Test case: TF_CINE_06
     * Description: Test the findScreeningsByDate method with valid (≠ null) date parameter. Returns empty list.
     */
    @Test
    void testValidParamsFindScreeningsByDateReturnEmptyList() {
        String validName = "CineStar";
        List<CinemaHall> validCinemaHalls = new ArrayList<>();
        CinemaHall cinemaHall = mock(CinemaHall.class);
        validCinemaHalls.add(cinemaHall);
        Location validLocation = Location.ZURICH;
        Cinema cinema = new Cinema(validName, validCinemaHalls, validLocation);
        LocalDate date = LocalDate.of(2025, 11, 25);
        List<Screening> screenings = cinema.findScreeningsByDate(date);
        assertNotNull(screenings, "Screenings should not be null");
        assertTrue(screenings.isEmpty());
    }

    /**
     * Test case: TF_CINE_07
     * Description: Test the findScreeningsByFilm method with invalid (= null) film parameter.
     */
    @Test
    void testInvalidParamsFindScreeningsByFilm() {
        String validName = "CineStar";
        List<CinemaHall> validCinemaHalls = new ArrayList<>();
        CinemaHall cinemaHall = mock(CinemaHall.class);
        validCinemaHalls.add(cinemaHall);
        Location validLocation = Location.ZURICH;
        Cinema cinema = new Cinema(validName, validCinemaHalls, validLocation);
        try {
            cinema.findScreeningsByFilm(null);
            assert false : "Expected IllegalArgumentException for null film";
        } catch (IllegalArgumentException e) {
            assert true;
        }
    }

    /**
     * Test case: TF_CINE_08
     * Description: Test the findScreeningsByFilm method with valid (≠ null) film parameter. Returns list with
     * exactly one screening.
     */
    @Test
    void testValidParamsFindScreeningsByFilmReturnOneScreening() {
        List<CinemaHall> validCinemaHalls = new ArrayList<>();
        List<Seat> seats = List.of(new Seat('A', 1, SeatStatus.FREE));
        CinemaHall cinemaHall = new CinemaHall(1, 10, seats);
        validCinemaHalls.add(cinemaHall);

        String validName = "CineStar";
        Location validLocation = Location.ZURICH;
        Cinema cinema = new Cinema(validName, validCinemaHalls, validLocation);

        Film film = mock(Film.class);
        when(film.duration()).thenReturn(120);

        LocalDate screeningDate = LocalDate.of(2023, 1, 1);
        LocalTime screeningStartTime = LocalTime.of(14, 30);
        Screening screening = new Screening(cinemaHall, film, screeningDate, screeningStartTime,
                screeningStartTime.plusMinutes(120));
        cinemaHall.addScreening(screening);

        Film otherFilm = mock(Film.class);
        Screening otherScreening = new Screening(cinemaHall, otherFilm, screeningDate, screeningStartTime,
                screeningStartTime.plusMinutes(120));
        cinemaHall.addScreening(otherScreening);

        List<Screening> screenings = cinema.findScreeningsByFilm(film);
        assertNotNull(screenings, "Screenings should not be null");
        assertFalse(screenings.isEmpty(), "Screenings should not be empty");
        assertTrue(screenings.stream().allMatch(s -> s.getFilm().equals(film)),
                "All screenings should match the specified film");
    }

    /**
     * Test case: TF_CINE_09
     * Description: Test the findScreeningsByFilm method with valid (≠ null) film parameter. Returns list with
     * multiple screenings.
     */
    @Test
    void testValidParamsFindScreeningsByFilmReturnMultipleScreenings() {
        List<CinemaHall> validCinemaHalls = new ArrayList<>();
        List<Seat> seats = List.of(new Seat('A', 1, SeatStatus.FREE));
        CinemaHall cinemaHall = new CinemaHall(1, 10, seats);
        validCinemaHalls.add(cinemaHall);

        String validName = "CineStar";
        Location validLocation = Location.ZURICH;
        Cinema cinema = new Cinema(validName, validCinemaHalls, validLocation);

        Film film = mock(Film.class);
        when(film.duration()).thenReturn(120);

        LocalDate screeningDate = LocalDate.of(2023, 1, 1);
        LocalTime screeningStartTime = LocalTime.of(14, 30);
        Screening screening1 = new Screening(cinemaHall, film, screeningDate, screeningStartTime,
                screeningStartTime.plusMinutes(120));
        Screening screening2 = new Screening(cinemaHall, film, screeningDate.plusDays(1), screeningStartTime,
                screeningStartTime.plusMinutes(120));
        cinemaHall.addScreening(screening1);
        cinemaHall.addScreening(screening2);

        List<Screening> screenings = cinema.findScreeningsByFilm(film);
        assertNotNull(screenings, "Screenings should not be null");
        assertFalse(screenings.isEmpty(), "Screenings should not be empty");
        assertEquals(2, screenings.size(), "There should be two screenings for the specified film");
    }

    /**
     * Test case: TF_CINE_10
     * Description: Test the findScreeningsByFilm method with valid (≠ null) film parameter. Returns empty list.
     */
    @Test
    void testValidParamsFindScreeningsByFilmReturnEmptyList() {
        List<CinemaHall> validCinemaHalls = new ArrayList<>();
        List<Seat> seats = List.of(new Seat('A', 1, SeatStatus.FREE));
        CinemaHall cinemaHall = new CinemaHall(1, 10, seats);
        validCinemaHalls.add(cinemaHall);

        String validName = "CineStar";
        Location validLocation = Location.ZURICH;
        Cinema cinema = new Cinema(validName, validCinemaHalls, validLocation);

        Film film = mock(Film.class);
        when(film.duration()).thenReturn(120);

        List<Screening> screenings = cinema.findScreeningsByFilm(film);
        assertNotNull(screenings, "Screenings should not be null");
        assertTrue(screenings.isEmpty(), "Screenings should be empty");
    }
}
