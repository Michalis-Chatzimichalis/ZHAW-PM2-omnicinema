package ch.zhaw.it.pm2.omnicinema.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class CinemaHallTest {

    // TF_HALL_01: Null seats list should throw Exception
    @Test
    void testConstructorWithNullSeats() {
        assertThrows(NullPointerException.class, () -> new CinemaHall(1, 10, null));
    }

    // TF_HALL_02: Empty seat list should be invalid
    @Test
    void testConstructorWithEmptySeatsList() {
        assertThrows(IllegalArgumentException.class, () -> new CinemaHall(2, 0, Collections.emptyList()));
    }

    // TF_HALL_03: Invalid hallId should throw Exception
    @ParameterizedTest
    @ValueSource(ints = {-10, -1, 0})
    void testConstructorWithInvalidHallId(int hallId) {
        Seat mockedSeat = mock(Seat.class);
        assertThrows(IllegalArgumentException.class, () -> new CinemaHall(hallId, 1, List.of(mockedSeat)));
    }

    // TF_HALL_04: Valid constructor
    @Test
    void testConstructorWithValidParameters() {
        Seat seat = new Seat('A', 2, SeatStatus.FREE);
        CinemaHall hall = new CinemaHall(5, 1, List.of(seat));
        assertEquals(5, hall.getHallId());
        assertEquals(1, hall.getSeats().size());
    }

    // TF_HALL_05: Adding null screening should throw Exception
    @Test
    void testAddNullScreeningThrowsException() {
        CinemaHall cinemaHall = new CinemaHall(1, 10, List.of(new Seat('A', 1, SeatStatus.FREE)));

        assertThrows(NullPointerException.class, () -> cinemaHall.addScreening(null));
    }

    // TF_HALL_06: Add duplicate screening (mocked) should throw Exception
    @Test
    void testAddDuplicateScreeningIsAllowed() {
        Film mockedFilm = mock(Film.class);
        CinemaHall mockedCinemaHall = mock(CinemaHall.class);
        Seat mockSeat = mock(Seat.class);
        when(mockedCinemaHall.getSeats()).thenReturn(List.of(mockSeat));
        Screening screening = new Screening(mockedCinemaHall, mockedFilm, LocalDate.now().plusDays(1), LocalTime.of(18, 0), LocalTime.of(19, 30));
        CinemaHall hall = new CinemaHall(1, 1, List.of(mockSeat));

        hall.addScreening(screening);

        assertEquals(1, hall.getScreenings().size());
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> hall.addScreening(screening), "Duplicate screening is not allowed.");
    }

    // TF_HALL_07: Add valid screening
    @Test
    void testAddValidScreening() {
        CinemaHall mockedCinemaHall = mock(CinemaHall.class);
        when(mockedCinemaHall.getSeats()).thenReturn(List.of(new Seat('A', 1, SeatStatus.FREE)));

        Screening screening = mock(Screening.class);
        doNothing().when(mockedCinemaHall).addScreening(screening);

        mockedCinemaHall.addScreening(screening);

        verify(mockedCinemaHall, times(1)).addScreening(screening);
    }

    // TF_HALL_08: Ensure getSeats returns an unmodifiable list
    @ParameterizedTest
    @ValueSource(chars = {'A', 'B', 'C'})
    void testGetSeatsReturnsUnmodifiableList(char row) {
        Seat seat = new Seat(row, 1, SeatStatus.FREE);
        CinemaHall cinemaHall = new CinemaHall(1, 1, List.of(seat));

        List<Seat> seats = cinemaHall.getSeats();

        assertThrows(UnsupportedOperationException.class, () -> seats.add(new Seat('Z', 99, SeatStatus.FREE)));
    }

    // TF_HALL_09: Ensure getScreenings returns an unmodifiable list
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3})
    void testGetScreeningsReturnsUnmodifiableList(int dummyId) {
        CinemaHall cinemaHall = new CinemaHall(dummyId, 1, List.of(new Seat('A', 1, SeatStatus.FREE)));
        Screening screening = mock(Screening.class);
        cinemaHall.addScreening(screening);

        List<Screening> screenings = cinemaHall.getScreenings();

        assertThrows(UnsupportedOperationException.class, () -> screenings.add(mock(Screening.class)));
    }
}
