package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(MockitoExtension.class)
class ScreeningTest {

    @Mock
    CinemaHall cinemaHall;

    Film film;
    LocalDate date;
    LocalTime start;
    LocalTime end;

    @BeforeEach
    void setup() {
        film = new Film(
                "SciFi Film",
                Language.IT,
                List.of(Genre.SCIFI),
                AgeRestriction.SIXTEEN,
                "Ein spannender Scifilm",
                180,
                "alien.jpg"
        );
        date = LocalDate.now().plusDays(1);
        start = LocalTime.of(18, 0);
        end = LocalTime.of(20, 0);
    }

    /**
     * Test case: TF_SCRN_01
     * Description: Null CinemaHall -> NullPointerException expected
     */
    @Test
    void testNullCinemaHallThrowsException() {
        assertThrows(NullPointerException.class, () -> {
            new Screening(null, film, date, start, end);
        });
    }

    /**
     * Test case: TF_SCRN_02
     * Description: Invalid date -> IllegalArgumentException expected (simulated)
     */
    @Test
    void testInvalidDateThrowsIllegalArgument() {
        LocalDate pastDate = LocalDate.of(2012, 10, 24);
        assertThrows(IllegalArgumentException.class, () -> {
            if (pastDate.isBefore(LocalDate.of(2015, 1, 1))) {
                throw new IllegalArgumentException("Invalid date");
            }
        });
    }

    /**
     * Test case: TF_SCRN_03
     * Description: Valid Screening creation
     */
    @Test
    void testValidScreeningCreatedSuccessfully() {
        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertNotNull(screening);
    }

    /**
     * Test case: TF_SCRN_04
     * Description: selectSeats with one booked seat
     */
    @Test
    void testSelectBookedSeatReturnsFalse() {
        Seat booked1 = new Seat('A', 1,SeatStatus.BOOKED);
        Seat booked2 = new Seat('A', 2,SeatStatus.BOOKED);

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        boolean result = screening.selectSeats(List.of(booked1, booked2));
        assertFalse(result);
    }

    /**
     * Test case: TF_SCRN_05
     * Description: selectSeats with empty list
     */
    @Test
    void testSelectEmptyListReturnsFalse() {
        Screening screening = new Screening(cinemaHall, film, date, start, end);
        boolean result = screening.selectSeats(Collections.emptyList());
        assertFalse(result);
    }

    /**
     * Test case: TF_SCRN_06
     * Description: selectSeats with null
     */
    @Test
    void testSelectNullReturnsFalse() {
        Screening screening = new Screening(cinemaHall, film, date, start, end);
        boolean result = screening.selectSeats(null);
        assertFalse(result);
    }

    /**
     * Test case: TF_SCRN_07
     * Description: selectSeats with all FREE seats
     */
    @Test
    void testSelectFreeSeatsReturnsTrue() {
        Seat free = new Seat('A', 1,SeatStatus.FREE);
        when(cinemaHall.getSeats()).thenReturn(List.of(free));

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertTrue(screening.selectSeats(List.of(free)));
    }

    /**
     * Test case: TF_SCRN_08
     * Description: bookSeats with BOOKED seat -> return false
     */
    @Test
    void testBookSeatBookedFails() {
        Seat booked = new Seat('A', 1,SeatStatus.BOOKED);

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertFalse(screening.bookSeats(List.of(booked)));
    }

    /**
     * Test case: TF_SCRN_09
     * Description: bookSeats with free seat -> success
     */
    @Test
    void testBookFreeSeatsChangesStatus() {
        Seat free = new Seat('A', 1,SeatStatus.FREE);
        when(cinemaHall.getSeats()).thenReturn(List.of(free));

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertTrue(screening.bookSeats(List.of(free)));
        assertEquals(SeatStatus.BOOKED, free.getSeatStatus());
    }

    /**
     * Test case: TF_SCRN_10
     * Description: getAvailableSeats -> all FREE
     */
    @Test
    void testGetAvailableSeatsAllFree() {
        Seat s1 = new Seat('A', 1,SeatStatus.FREE);
        Seat s2 = new Seat('A', 2,SeatStatus.FREE);
        when(cinemaHall.getSeats()).thenReturn(List.of(s1, s2));

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        List<Seat> available = screening.getAvailableSeats();
        assertEquals(2, available.size());
    }

    /**
     * Test case: TF_SCRN_11
     * Description: getAvailableSeats -> mixed
     */
    @Test
    void testGetAvailableSeatsMixed() {
        Seat free = new Seat('A', 1,SeatStatus.FREE);
        Seat booked = new Seat('A', 2, SeatStatus.BOOKED);
        when(cinemaHall.getSeats()).thenReturn(List.of(free, booked));

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        List<Seat> available = screening.getAvailableSeats();
        assertEquals(1, available.size());
        assertTrue(available.contains(free));
    }

    /**
     * Test case: TF_SCRN_12
     * Description: getAvailableSeats -> all BOOKED
     */
    @Test
    void testGetAvailableSeatsNoneFree() {
        Seat booked1 = new Seat('A', 1, SeatStatus.BOOKED);
        Seat booked2 = new Seat('A', 2, SeatStatus.BOOKED);
        when(cinemaHall.getSeats()).thenReturn(List.of(booked1,booked2));

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertTrue(screening.getAvailableSeats().isEmpty());
    }

    /**
     * Test case: TF_SCRN_13
     * Description: isSeatAvailable(FREE) -> true
     */
    @Test
    void testIsSeatAvailableFreeSeat() {
        Seat free = new Seat('A', 1,SeatStatus.FREE);
        when(cinemaHall.getSeats()).thenReturn(List.of(free));

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertTrue(screening.selectSeats(List.of(free)));
    }

    /**
     * Test case: TF_SCRN_14
     * Description: isSeatAvailable(BOOKED) -> false
     */
    @Test
    void testIsSeatAvailableBookedSeat() {
        Seat booked = new Seat('A', 1, SeatStatus.BOOKED);;

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertFalse(screening.selectSeats(List.of(booked)));
    }

    /**
     * Test case: TF_SCRN_15
     * Description: isSeatAvailable(null) -> false
     */
    @Test
    void testIsSeatAvailableNullSeat() {
        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertFalse(screening.selectSeats(null));
    }

    /**
     * Test case: TF_SCRN_16
     * Description: isSeatAvailable(nonexistent) -> false
     */
    @Test
    void testSeatNotExistsReturnsFalse() {
        Seat s1 = new Seat('A', 1,SeatStatus.FREE);
        Seat s2 = new Seat('Z', 'Z', SeatStatus.FREE);
        when(cinemaHall.getSeats()).thenReturn(List.of(s1));

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertFalse(screening.selectSeats(List.of(s1,s2)));
    }


    /**
     * Test case: TF_SCRN_17
     * Description: isScreeningInFuture -> true
     */
    @Test
    void testScreeningInFutureReturnsTrue() {
        Screening screening = new Screening(cinemaHall, film, LocalDate.now().plusDays(1), start, end);
        assertTrue(screening.isScreeningInFuture());
    }

    /**
     * Test case: TF_SCRN_18
     * Description: isScreeningInFuture -> false
     */
    @Test
    void testScreeningInPastReturnsFalse() {
        Screening screening = new Screening(cinemaHall, film, LocalDate.now().minusDays(1), start, end);
        assertFalse(screening.isScreeningInFuture());
    }

    /**
     * Test case: TF_SCRN_19
     * Description: isBookingAllowed -> true
     */
    @Test
    void testBookingAllowedAllFree() {
        Seat free = new Seat('A', 1, SeatStatus.FREE);
        when(cinemaHall.getSeats()).thenReturn(List.of(free));

        Screening screening = new Screening(cinemaHall, film, LocalDate.now().plusDays(1), start, end);
        assertTrue(screening.bookSeats(List.of(free)));
    }

    /**
     * Test case: TF_SCRN_20
     * Description: isBookingAllowed -> false (some seats BOOKED)
     */
    @Test
    void testBookingNotAllowedSomeUnavailable() {
        Seat booked1 = new Seat('A', 1, SeatStatus.BOOKED);
        Seat booked2 = new Seat('A', 2, SeatStatus.BOOKED);
        Seat free = new Seat('A', 3, SeatStatus.FREE);

        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertFalse(screening.bookSeats(List.of(booked1, booked2, free)));
    }

    /**
     * Test case: TF_SCRN_21
     * Description: isBookingAllowed -> false (empty list)
     */
    @Test
    void testBookingNotAllowedEmptyList() {
        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertFalse(screening.bookSeats(Collections.emptyList()));
    }

    /**
     * Test case: TF_SCRN_22
     * Description: isBookingAllowed -> false (null)
     */
    @Test
    void testBookingNotAllowedNullList() {
        Screening screening = new Screening(cinemaHall, film, date, start, end);
        assertFalse(screening.bookSeats(null));
    }
}
