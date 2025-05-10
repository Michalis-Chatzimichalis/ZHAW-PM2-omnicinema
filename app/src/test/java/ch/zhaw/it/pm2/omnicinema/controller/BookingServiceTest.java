package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.model.SeatStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookingServiceTest {

    private BookingService bookingService;
    private Screening mockedScreening;
    private Seat mockedSeat;

    @BeforeEach
    void setUp() {
        mockedScreening = mock(Screening.class);
        mockedSeat = mock(Seat.class);
        bookingService = new BookingService(mockedScreening);
    }

    // TF_BKS_01: Test for toggleSeatSelection with null seat
    @Test
    void testToggleSeatSelectionNullSeat() {
        assertThrows(NullPointerException.class, () -> bookingService.toggleSeatSelection(null));
    }

    // TF_BKS_02: Test for toggleSeatSelection with seat that is valid
    @Test
    void testToggleSeatSelectionValidSeat() {
        when(mockedScreening.selectSeats(List.of(mockedSeat))).thenReturn(true);
        when(mockedSeat.getSeatStatus()).thenReturn(SeatStatus.FREE);

        boolean result = bookingService.toggleSeatSelection(mockedSeat);

        assertTrue(result);
        assertTrue(bookingService.getSelectedSeats().contains(mockedSeat));
    }

    // TF_BKS_03: Test for toggleSeatSelection with seat that is invalid
    @Test
    void testToggleSeatSelectionInvalidSeat() {
        when(mockedScreening.selectSeats(List.of(mockedSeat))).thenReturn(false);

        boolean result = bookingService.toggleSeatSelection(mockedSeat);

        assertFalse(result);
        assertFalse(bookingService.getSelectedSeats().contains(mockedSeat));
    }

    // TF_BKS_04: Test for toggleSeatSelection with seat that is unavailable
    @Test
    void testToggleSeatSelectionUnavailableSeat() {
        when(mockedSeat.getSeatStatus()).thenReturn(SeatStatus.BOOKED);

        boolean result = bookingService.toggleSeatSelection(mockedSeat);

        assertFalse(result);
        assertFalse(bookingService.getSelectedSeats().contains(mockedSeat));
    }

    // TF_BKS_05: Test for toggleSeatSelection with seat that is already selected
    @Test
    void testToggleSeatSelectionAlreadySelectedSeat() {
        when(mockedScreening.selectSeats(List.of(mockedSeat))).thenReturn(true);
        when(mockedSeat.getSeatStatus()).thenReturn(SeatStatus.FREE);

        bookingService.toggleSeatSelection(mockedSeat); // Select the seat
        boolean result = bookingService.toggleSeatSelection(mockedSeat); // Try selecting again

        assertFalse(result);
        assertFalse(bookingService.getSelectedSeats().contains(mockedSeat));
    }

    // TF_BKS_06: Test for bookSeats that succeeds
    @Test
    void testBookSeatsSuccess() {
        when(mockedScreening.bookSeats(anyList())).thenReturn(true);

        boolean result = bookingService.bookSeats();

        assertTrue(result);
    }

    // TF_BKS_07: Test for bookSeats that fails
    @Test
    void testBookSeatsFailure() {
        when(mockedScreening.bookSeats(anyList())).thenReturn(false);

        boolean result = bookingService.bookSeats();

        assertFalse(result);
    }

    // TF_BKS_08: Test for bookSeats that throws an exception
    @Test
    void testBookSeatsThrowsException() {
        when(mockedScreening.bookSeats(anyList())).thenThrow(new RuntimeException("Booking failed"));

        assertThrows(RuntimeException.class, () -> bookingService.bookSeats());
    }

    //TF_BKS_09: Test for clearSelectedSeats
    @Test
    void testClearSelectedSeats() {
        bookingService.clearSelectedSeats();

        assertTrue(bookingService.getSelectedSeats().isEmpty());
    }

    // TF_BKS_10: Test for getSelectedSeats that returns a copy of selectedSeats
    @Test
    void testGetSelectedSeatsReturnsCopy() {
        Seat seat1 = new Seat('A', 1, SeatStatus.FREE);
        when(mockedScreening.selectSeats(List.of(seat1))).thenReturn(true);

        bookingService.toggleSeatSelection(seat1);
        List<Seat> selectedSeats = bookingService.getSelectedSeats();

        assertNotSame(selectedSeats, bookingService.getSelectedSeats());
        assertEquals(1, selectedSeats.size());
        assertTrue(selectedSeats.contains(seat1));
    }

    //TF_BKS_11: Test for getFormattedSelectedSeats with no seats
    @Test
    void testGetFormattedSelectedSeatsWithNoSeats() {
        String formattedSeats = bookingService.getFormattedSelectedSeats();

        assertEquals("", formattedSeats);
    }

    // TF_BKS_12: Test for getFormattedSelectedSeats with multiple seats
    @Test
    void testGetFormattedSelectedSeats() {
        Seat seat1 = new Seat('A', 1, SeatStatus.FREE);
        Seat seat2 = new Seat('B', 2, SeatStatus.FREE);

        when(mockedScreening.selectSeats(List.of(seat1))).thenReturn(true);
        when(mockedScreening.selectSeats(List.of(seat2))).thenReturn(true);

        bookingService.toggleSeatSelection(seat1);
        bookingService.toggleSeatSelection(seat2);

        String formattedSeats = bookingService.getFormattedSelectedSeats();

        assertEquals("Row A, Seat 1\nRow B, Seat 2", formattedSeats);
    }
}
